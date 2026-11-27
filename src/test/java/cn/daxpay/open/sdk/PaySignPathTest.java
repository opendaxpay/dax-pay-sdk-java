package cn.daxpay.open.sdk;

import cn.daxpay.open.sdk.util.PaySignUtil;
import cn.daxpay.open.sdk.util.RsaSignUtil;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/// 请求签名新口径：待签串 = 方法大写 + "\n" + 路径 + "\n" + 旧待签串
///
/// 旧口径向量由 [GoldenVectorTest] 锁定（旧算法保持不变），
/// 本测试用同一组 V1 报文与测试私钥新增新口径黄金向量，并覆盖退化分支。
class PaySignPathTest {

    /// 与 GoldenVectorTest V1 相同的基础支付请求报文
    private static final String JSON =
            "{\"mchNo\":\"M200000001\",\"appId\":\"APP001\",\"reqId\":\"REQ20250805143000001\"," +
                    "\"reqTime\":\"2025-08-05 14:30:00\",\"nonceStr\":\"5K8264ILTKCH16CQ2502SI8ZNMTM67VS\"," +
                    "\"bizOrderNo\":\"PAY20250805143000001\",\"title\":\"测试商品\",\"amount\":100," +
                    "\"method\":\"wechat_qr\",\"notifyUrl\":\"https://example.com/notify\"}";

    private static final String OLD_SIGN_STR =
            "amount=100&appId=APP001&bizOrderNo=PAY20250805143000001&mchNo=M200000001" +
                    "&method=wechat_qr&nonceStr=5K8264ILTKCH16CQ2502SI8ZNMTM67VS" +
                    "&notifyUrl=https://example.com/notify&reqId=REQ20250805143000001" +
                    "&reqTime=2025-08-05 14:30:00&title=测试商品";

    /// 新口径黄金签名（测试私钥固定，openssl 生成并验签通过）
    private static final String NEW_SIGN =
            "ONEiWdYTKZc7pQn939eGK0WbCmNcoU1goEzjhlqw/HxI9L8TtTF4VO3VhM2o4JCeQKIZUS/kzoRpwRgwBu2h" +
                    "sdrNWurMCX8/qo4rid1HhhUUVLfIlabRCMSduizbtOr8qvhQbm5ENOWVqykJggC1/Clng/uwkXKJpMVbycEcKurP9yb" +
                    "zMpXVVG1awFgFYtlEvRcWBOLO7s4yGmMynEO6uXa95/Vy7YBqLNh19xDIPDNhd7CuYC2Q4G97aI/ClDRVKM5drfod7Qu" +
                    "+6kILdFzMLI4rVZjt6/oCXeYI1hfki6hbaicP9sG05Q4RFKZqD+7xCVAcW2fGOhnH9CuFn7vZMw==";

    @Test
    @DisplayName("新口径：方法大写 + 路径 + 旧待签串，签名可验")
    void buildSignStr_bindsMethodAndPath() {
        String expected = "POST\n/unipay/pay\n" + OLD_SIGN_STR;

        // 方法自动转大写，路径原样参与
        assertEquals(expected, PaySignUtil.buildSignStr(JSON, "POST", "/unipay/pay"));
        assertEquals(expected, PaySignUtil.buildSignStr(JSON, "post", "/unipay/pay"));

        // 黄金向量：签名值与验签同时锁定
        assertEquals(NEW_SIGN, PaySignUtil.sign(JSON, GoldenVectorTest.PRIVATE_KEY, "post", "/unipay/pay"));
        assertTrue(RsaSignUtil.verify(expected, NEW_SIGN, GoldenVectorTest.PUBLIC_KEY));
    }

    @Test
    @DisplayName("方法/路径为空时退化为旧口径（响应验签与内部调用走这个分支）")
    void buildSignStr_degradesToLegacy() {
        assertEquals(OLD_SIGN_STR, PaySignUtil.buildSignStr(JSON, null, null));
        assertEquals(OLD_SIGN_STR, PaySignUtil.buildSignStr(JSON, "POST", " "));
        assertEquals(OLD_SIGN_STR, PaySignUtil.buildSignStr(JSON, "", "/unipay/pay"));
        // 旧口径单参 sign 仍待签旧串且可验(签名值本身由 GoldenVectorTest V1 锁定)
        assertTrue(RsaSignUtil.verify(OLD_SIGN_STR,
                PaySignUtil.sign(JSON, GoldenVectorTest.PRIVATE_KEY), GoldenVectorTest.PUBLIC_KEY));
    }
}
