package cn.daxpay.open.sdk;

import cn.daxpay.open.sdk.param.CloseParam;
import cn.hutool.json.JSONUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/// # 关单参数序列化
///
/// 锁定 `useCancel` 恒定序列化且默认 false：平台按「反序列化 → 重新序列化」构造待签串，
/// 后端该字段为非包装 boolean，未传时会被反序列化为 false 并进入待签串，
/// 因此 SDK 必须默认携带该字段，否则两边待签串错位导致验签失败。
class CloseParamTest {

    @Test
    void shouldSerializeUseCancelFalseByDefault() {
        String json = JSONUtil.toJsonStr(new CloseParam().setOrderNo("PAY_20261127001"));
        assertTrue(json.contains("\"useCancel\":false"), json);
    }

    @Test
    void shouldKeepExplicitUseCancel() {
        String json = JSONUtil.toJsonStr(new CloseParam()
                .setOrderNo("PAY_20261127002")
                .setUseCancel(true));
        assertTrue(json.contains("\"useCancel\":true"), json);
    }
}
