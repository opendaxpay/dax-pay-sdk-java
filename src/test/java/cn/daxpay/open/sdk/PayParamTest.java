package cn.daxpay.open.sdk;

import cn.daxpay.open.sdk.net.DaxPayClient;
import cn.daxpay.open.sdk.net.DaxPayConfig;
import cn.daxpay.open.sdk.param.PayParam;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/// # 支付参数入口校验
///
/// 锁定「直接指定通道商户」的前置约束：能力必填（与平台 PayRouteService#resolveDirect 同口径），
/// 以及新增路由/风控字段的正常读写与 JSON 映射。
class PayParamTest {

    private final DaxPayClient client = new DaxPayClient(new DaxPayConfig());

    @Test
    @DisplayName("直接指定通道商户时支付能力必填")
    void shouldRejectDirectRouteWithoutCapability() {
        PayParam param = new PayParam()
                .setBizOrderNo("PAY_20261127001")
                .setTitle("联调订单")
                .setAmount(1L)
                .setChannelMchNo("C200000001");
        RuntimeException e = assertThrows(RuntimeException.class, () -> client.pay(param));
        assertTrue(e.getMessage().contains("capability"), e.getMessage());
    }

    @Test
    @DisplayName("通道商户号与客户端 IP 可正常读写")
    void shouldCarryRoutingAndClientIp() {
        PayParam param = new PayParam()
                .setChannelMchNo("C200000001")
                .setClientIp("203.0.113.9");
        assertEquals("C200000001", param.getChannelMchNo());
        assertEquals("203.0.113.9", param.getClientIp());
    }

    @Test
    @DisplayName("channelMchNo/clientIp 可经 Hutool toBean 映射（Demo 页面 JSON → PayParam 的桥）")
    void shouldMapRoutingFieldsFromJson() {
        JSONObject json = JSONUtil.parseObj(
                "{\"bizOrderNo\":\"PAY_20261127002\",\"channelMchNo\":\"C200000001\","
                        + "\"capability\":\"wechat_qr\",\"clientIp\":\"203.0.113.9\"}");
        PayParam param = json.toBean(PayParam.class);
        assertEquals("C200000001", param.getChannelMchNo());
        assertEquals("wechat_qr", param.getCapability());
        assertEquals("203.0.113.9", param.getClientIp());
    }
}
