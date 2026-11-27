package cn.daxpay.open.sdk.param;

/// # 查询支付订单请求参数
///
/// 对照契约 6.4 节（orderNo / bizOrderNo / outOrderNo 至少传一个或组合，优先 orderNo；公共字段由 DaxPayClient 注入）。
/// orderNo 兼容「资金交易号(tradeNo，PAY… 优先)」与「平台业务单号(orderNo，ORD…)」，普通单与网关单均可查。
/// 查不到返回 10405，按单号多命中返回 20044。
public class PayQueryParam {

    /// 平台单号（资金交易号优先，兼容平台业务单号）
    private String orderNo;
    /// 商户订单号
    private String bizOrderNo;
    /// 通道系统交易号
    private String outOrderNo;

    public String getOrderNo() {
        return orderNo;
    }

    public PayQueryParam setOrderNo(String orderNo) {
        this.orderNo = orderNo;
        return this;
    }

    public String getBizOrderNo() {
        return bizOrderNo;
    }

    public PayQueryParam setBizOrderNo(String bizOrderNo) {
        this.bizOrderNo = bizOrderNo;
        return this;
    }

    public String getOutOrderNo() {
        return outOrderNo;
    }

    public PayQueryParam setOutOrderNo(String outOrderNo) {
        this.outOrderNo = outOrderNo;
        return this;
    }
}
