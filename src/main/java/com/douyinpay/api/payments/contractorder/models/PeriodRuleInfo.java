package com.douyinpay.api.payments.contractorder.models;

import static com.douyinpay.util.StringUtil.toIndentedString;

import com.google.gson.annotations.SerializedName;

/** 周期扣款参数 */
public class PeriodRuleInfo {
  /**
   * 字段含义：正价期参数。
   * 格式规则：对象。
   * 业务规则：period_rule_info 存在时必填，表示用户签约完成后正价期的周期与续费金额参数。
   * 示例：{"period_type":"MONTH","period_count":1,"renew_amount":{"currency":"CNY","total":1990}}
   */
  @SerializedName("normal_period_info")
  private NormalPeriodInfo normalPeriodInfo;
  /**
   * 字段含义：优惠期参数。
   * 格式规则：对象。
   * 业务规则：用户首次购买商品存在与正价续费金额或周期不同的优惠活动时必填。
   * 示例：{"discount_activity_type":"TRIAL_OFFER","discount_period_type":"DAY","discount_period_count":7,"discount_amount":{"currency":"CNY","total":200}}
   */
  @SerializedName("discount_period_info")
  private DiscountPeriodInfo discountPeriodInfo;

  public NormalPeriodInfo getNormalPeriodInfo() {
    return normalPeriodInfo;
  }

  public void setNormalPeriodInfo(NormalPeriodInfo normalPeriodInfo) {
    this.normalPeriodInfo = normalPeriodInfo;
  }

  public DiscountPeriodInfo getDiscountPeriodInfo() {
    return discountPeriodInfo;
  }

  public void setDiscountPeriodInfo(DiscountPeriodInfo discountPeriodInfo) {
    this.discountPeriodInfo = discountPeriodInfo;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PeriodRuleInfo {\n");
    sb.append("    normalPeriodInfo: ").append(toIndentedString(normalPeriodInfo)).append("\n");
    sb.append("    discountPeriodInfo: ").append(toIndentedString(discountPeriodInfo)).append("\n");
    sb.append("}");
    return sb.toString();
  }
}
