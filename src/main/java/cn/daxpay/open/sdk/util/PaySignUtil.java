package cn.daxpay.open.sdk.util;

import java.util.Locale;
import java.util.TreeMap;
import java.util.Objects;

/// # 签名/验签入口
///
/// 统一走 JSON 路径（对照后端 [PaySignUtil] 的 verify(json)）。
/// 平台按报文规范字面量构造签名串：时间字段为北京时间 `yyyy-MM-dd HH:mm:ss`，
/// 故 SDK 必须对**将要发送的 JSON 字符串**签名，保证签名串与发送报文逐字节一致。
/// 请勿先反序列化为对象再签名——对象扁平化会丢失原始字面量（数字精度、时间格式）。
///
/// ## 请求待签串绑定方法与路径
/// 新口径：`HTTP方法大写 + "\n" + 请求路径 + "\n" + 旧待签串`；平台过渡期同时接受旧/新两种签名，
/// SDK 自本版本起默认新口径。响应验签仍按旧口径（平台响应签名只覆盖响应体）。
public final class PaySignUtil {

    private PaySignUtil() {
    }

    /// 签名（对 JSON 字符串签名，旧口径：只签请求体）
    public static String sign(String json, String privateKeyContent) {
        return sign(json, privateKeyContent, null, null);
    }

    /// 签名（新口径：方法 + 路径 + 旧待签串；方法/路径为空时退化旧口径）
    ///
    /// @param json              将要发送的 JSON 字面量（不含 sign）
    /// @param privateKeyContent 商户私钥
    /// @param httpMethod        HTTP 方法（自动转大写）
    /// @param requestPath       接口路径（不含 query 与反向代理前缀，与平台 getRequestURI 去 contextPath 后一致）
    public static String sign(String json, String privateKeyContent, String httpMethod, String requestPath) {
        String signStr = buildSignStr(json, httpMethod, requestPath);
        return RsaSignUtil.sign(signStr, privateKeyContent);
    }

    /// 构造待签串（供签名与自检使用）
    ///
    /// 新口径 = 方法大写 + 换行 + 路径 + 换行 + 旧待签串；方法/路径任一为空时只返回旧待签串。
    public static String buildSignStr(String json, String httpMethod, String requestPath) {
        String oldSignStr = JsonSignStrUtil.buildSignStr(json);
        if (Objects.isNull(httpMethod) || httpMethod.trim().isEmpty()
                || Objects.isNull(requestPath) || requestPath.trim().isEmpty()) {
            return oldSignStr;
        }
        return httpMethod.toUpperCase(Locale.ROOT) + "\n" + requestPath + "\n" + oldSignStr;
    }

    /// 验签（对 JSON 字符串验签）
    public static boolean verify(String json, String publicKeyContent) {
        TreeMap<String, String> map = JsonSignStrUtil.buildSortedMap(json);
        String sign = map.remove("sign");
        if (Objects.isNull(sign) || sign.isEmpty()) {
            return false;
        }
        String signStr = JsonSignStrUtil.buildSignStr(map);
        return RsaSignUtil.verify(signStr, sign, publicKeyContent);
    }
}
