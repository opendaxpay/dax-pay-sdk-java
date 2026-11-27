package cn.daxpay.open.sdk.result;

/// # 支付下单响应结果
///
/// 对照契约 6.1 节 NormalPayResult
public class NormalPayResult {

    /// 商户订单号
    private String bizOrderNo;
    /// 平台业务单号
    private String orderNo;
    /// 资金交易号
    private String tradeNo;
    /// 支付状态（对外统一枚举）：wait/progress/success/fail/close/cancel/timeout
    private String status;
    /// 资金态原始编码：init/processing/success/fail/close/cancel
    private String fundStatus;
    /// 支付参数体（二维码链接/调起参数/跳转 URL）
    private String payBody;
    /// 支付参数体类型：link/jsapi/from/identifier/qr_code/json/stripe_checkout/stripe_intent
    private String payBodyType;

    public String getBizOrderNo() {
        return bizOrderNo;
    }

    public NormalPayResult setBizOrderNo(String bizOrderNo) {
        this.bizOrderNo = bizOrderNo;
        return this;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public NormalPayResult setOrderNo(String orderNo) {
        this.orderNo = orderNo;
        return this;
    }

    public String getTradeNo() {
        return tradeNo;
    }

    public NormalPayResult setTradeNo(String tradeNo) {
        this.tradeNo = tradeNo;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public NormalPayResult setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getFundStatus() {
        return fundStatus;
    }

    public NormalPayResult setFundStatus(String fundStatus) {
        this.fundStatus = fundStatus;
        return this;
    }

    public String getPayBody() {
        return payBody;
    }

    public NormalPayResult setPayBody(String payBody) {
        this.payBody = payBody;
        return this;
    }

    public String getPayBodyType() {
        return payBodyType;
    }

    public NormalPayResult setPayBodyType(String payBodyType) {
        this.payBodyType = payBodyType;
        return this;
    }
}
