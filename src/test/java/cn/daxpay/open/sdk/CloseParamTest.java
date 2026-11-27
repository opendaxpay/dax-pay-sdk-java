package cn.daxpay.open.sdk;

import cn.daxpay.open.sdk.param.CloseParam;
import cn.hutool.json.JSONUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/// # 关单参数序列化
///
/// 锁定 `useCancel` 恒定序列化且默认 false：平台按「反序列化 → 重新序列化」构造待签串。
/// 后端已改为包装 Boolean（null 时该字段不参与待签串，兼容旧版非包装实现）；
/// SDK 恒定传 false，服务端两代实现均可通过，不传会导致两边待签串错位。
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
