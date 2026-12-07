package com.douyinpay.api.payments.contractorder.models;

import static com.douyinpay.util.StringUtil.toIndentedString;

import com.google.gson.annotations.SerializedName;

/** 优惠期参数 */
public class DiscountPeriodInfo {
  /**
   * 字段含义：优惠活动类型。
   * 格式规则：字符串，长度 1-32 位。
   * 业务规则：FIRST_TIME_OFFER 表示首期优惠活动，优惠期与扣款周期相同，例如连续包月会员的首月优惠；TRIAL_OFFER 表示体验期优惠活动，优惠期与扣款周期不同，例如连续包月会员前 7 天 2 元。
   * 示例：TRIAL_OFFER
   */
  @SerializedName("discount_activity_type")
  private String discountActivityType;
  /**
   * 字段含义：优惠期周期类型。
   * 格式规则：字符串，长度 1-16 位。
   * 业务规则：DAY 表示优惠期按天计算；MONTH 表示优惠期按自然月计算，首季优惠为 3 个月，首年优惠为 12 个月；与优惠期周期数共同确定优惠周期。
   * 示例：DAY
   */
  @SerializedName("discount_period_type")
  private String discountPeriodType;
  /**
   * 字段含义：优惠期周期数。
   * 格式规则：正整数，取值 ≥1；当 discount_period_type=DAY 时必须 ≥7。
   * 业务规则：与优惠期周期类型共同确定优惠周期，例如 discount_period_type=DAY、discount_period_count=7 表示前 7 天的体验优惠活动。
   * 示例：7
   */
  @SerializedName("discount_period_count")
  private Integer discountPeriodCount;
  /**
   * 字段含义：优惠期金额。
   * 格式规则：对象，金额单位为分。
   * 业务规则：用户购买商品的优惠期价格。
   * 示例：{"currency":"CNY","total":200}
   */
  @SerializedName("discount_amount")
  private Amount discountAmount;

  public String getDiscountActivityType() {
    return discountActivityType;
  }

  public void setDiscountActivityType(String discountActivityType) {
    this.discountActivityType = discountActivityType;
  }

  public String getDiscountPeriodType() {
    return discountPeriodType;
  }

  public void setDiscountPeriodType(String discountPeriodType) {
    this.discountPeriodType = discountPeriodType;
  }

  public Integer getDiscountPeriodCount() {
    return discountPeriodCount;
  }

  public void setDiscountPeriodCount(Integer discountPeriodCount) {
    this.discountPeriodCount = discountPeriodCount;
  }

  public Amount getDiscountAmount() {
    return discountAmount;
  }

  public void setDiscountAmount(Amount discountAmount) {
    this.discountAmount = discountAmount;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DiscountPeriodInfo {\n");
    sb.append("    discountActivityType: ").append(toIndentedString(discountActivityType)).append("\n");
    sb.append("    discountPeriodType: ").append(toIndentedString(discountPeriodType)).append("\n");
    sb.append("    discountPeriodCount: ").append(toIndentedString(discountPeriodCount)).append("\n");
    sb.append("    discountAmount: ").append(toIndentedString(discountAmount)).append("\n");
    sb.append("}");
    return sb.toString();
  }
}
