package com.douyinpay.api.payments.contractorder.models;

import static com.douyinpay.util.StringUtil.toIndentedString;

import com.google.gson.annotations.SerializedName;

/** 正价期参数 */
public class NormalPeriodInfo {
  /**
   * 字段含义：正价周期类型。
   * 格式规则：字符串，长度 1-16 位。
   * 业务规则：DAY 表示扣款周期按天计算，间隔固定天数周期的自动续费；MONTH 表示扣款周期按自然月计算，季度为 3 个月，年度为 12 个月；与正价周期数共同确定扣款周期。
   * 示例：MONTH
   */
  @SerializedName("period_type")
  private String periodType;
  /**
   * 字段含义：正价周期。
   * 格式规则：正整数，取值 ≥1。
   * 业务规则：与正价周期类型共同确定扣款周期，例如 period_type=DAY、period_count=30 表示自签约成功日期起每隔 30 天可进行一次自动续费。
   * 示例：1
   */
  @SerializedName("period_count")
  private Integer periodCount;
  /**
   * 字段含义：正价续费金额。
   * 格式规则：对象，金额单位为分。
   * 业务规则：自动续费扣款的正价金额，即续费扣款的最大金额。
   * 示例：{"currency":"CNY","total":1990}
   */
  @SerializedName("renew_amount")
  private Amount renewAmount;

  public String getPeriodType() {
    return periodType;
  }

  public void setPeriodType(String periodType) {
    this.periodType = periodType;
  }

  public Integer getPeriodCount() {
    return periodCount;
  }

  public void setPeriodCount(Integer periodCount) {
    this.periodCount = periodCount;
  }

  public Amount getRenewAmount() {
    return renewAmount;
  }

  public void setRenewAmount(Amount renewAmount) {
    this.renewAmount = renewAmount;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class NormalPeriodInfo {\n");
    sb.append("    periodType: ").append(toIndentedString(periodType)).append("\n");
    sb.append("    periodCount: ").append(toIndentedString(periodCount)).append("\n");
    sb.append("    renewAmount: ").append(toIndentedString(renewAmount)).append("\n");
    sb.append("}");
    return sb.toString();
  }
}
