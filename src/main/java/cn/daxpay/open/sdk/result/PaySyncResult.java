package cn.daxpay.open.sdk.result;

/// # 支付订单同步结果
///
/// 对照契约 6.11 节。返回同步后的订单状态、是否发生状态订正，以及定位后的单号（便于商户核对）。
public class PaySyncResult {

    /// 平台业务单号
    private String orderNo;
    /// 资金交易号
    private String tradeNo;
    /// 商户订单号
    private String bizOrderNo;
    /// 交易形态：normal-普通支付 / gateway-网关支付
    private String tradeType;
    /// 同步后的支付订单状态（对外统一枚举）：wait/progress/success/fail/close/cancel/timeout
    private String orderStatus;
    /// 资金态原始编码：init/processing/success/fail/close/cancel
    private String fundStatus;
    /// 本次同步是否订正了本地状态（true=本地状态被通道结果修正）
    private boolean adjust;

    public String getOrderNo() {
        return orderNo;
    }

    public PaySyncResult setOrderNo(String orderNo) {
        this.orderNo = orderNo;
        return this;
    }

    public String getTradeNo() {
        return tradeNo;
    }

    public PaySyncResult setTradeNo(String tradeNo) {
        this.tradeNo = tradeNo;
        return this;
    }

    public String getBizOrderNo() {
        return bizOrderNo;
    }

    public PaySyncResult setBizOrderNo(String bizOrderNo) {
        this.bizOrderNo = bizOrderNo;
        return this;
    }

    public String getTradeType() {
        return tradeType;
    }

    public PaySyncResult setTradeType(String tradeType) {
        this.tradeType = tradeType;
        return this;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public PaySyncResult setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
        return this;
    }

    public String getFundStatus() {
        return fundStatus;
    }

    public PaySyncResult setFundStatus(String fundStatus) {
        this.fundStatus = fundStatus;
        return this;
    }

    public boolean isAdjust() {
        return adjust;
    }

    public PaySyncResult setAdjust(boolean adjust) {
        this.adjust = adjust;
        return this;
    }
}
