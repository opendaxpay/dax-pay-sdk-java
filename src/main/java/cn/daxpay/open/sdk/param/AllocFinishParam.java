package cn.daxpay.open.sdk.param;

/// # 分账完结请求参数
///
/// 对照契约 6.8.1 节。仅多次分账（`finishMode=manual`）未完结的订单可调用，
/// 对已分账未完结的订单发起完结，解冻剩余冻结资金给商户本身。
/// `bizAllocNo` 为幂等键，与分账单**共用同一维度**（已有分账单用过的号不可复用，须传新号）。
public class AllocFinishParam {

    /// 商户分账单号（幂等键，必填，不可与已有分账单重复）
    private String bizAllocNo;
    /// 原支付资金交易号（与 bizOrderNo 二选一，优先本字段）
    private String tradeNo;
    /// 原支付商户业务订单号
    private String bizOrderNo;
    /// 完结描述
    private String description;
    /// 商户扩展参数，回调时原样返回
    private String attach;
    /// 异步通知地址
    private String notifyUrl;

    public String getBizAllocNo() {
        return bizAllocNo;
    }

    public AllocFinishParam setBizAllocNo(String bizAllocNo) {
        this.bizAllocNo = bizAllocNo;
        return this;
    }

    public String getTradeNo() {
        return tradeNo;
    }

    public AllocFinishParam setTradeNo(String tradeNo) {
        this.tradeNo = tradeNo;
        return this;
    }

    public String getBizOrderNo() {
        return bizOrderNo;
    }

    public AllocFinishParam setBizOrderNo(String bizOrderNo) {
        this.bizOrderNo = bizOrderNo;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public AllocFinishParam setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getAttach() {
        return attach;
    }

    public AllocFinishParam setAttach(String attach) {
        this.attach = attach;
        return this;
    }

    public String getNotifyUrl() {
        return notifyUrl;
    }

    public AllocFinishParam setNotifyUrl(String notifyUrl) {
        this.notifyUrl = notifyUrl;
        return this;
    }
}
