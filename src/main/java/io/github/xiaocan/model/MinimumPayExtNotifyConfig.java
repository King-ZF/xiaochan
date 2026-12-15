package io.github.xiaocan.model;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 最大金额差提醒
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MinimumPayExtNotifyConfig extends AbstractExtNotifyConfig{

    /**
     * 最小实付，大于等于1
     * 最小实付=返现门槛-返现金额
     */
    @Min(value = 1)
    private BigDecimal minimumPay;

    /**
     * 距离限制（公里），为空表示不限制距离
     * 配置后仅推送距离监控位置不超过该距离的门店
     */
    @DecimalMin(value = "0", inclusive = false, message = "距离限制必须大于0")
    private BigDecimal maxDistanceKm;
}
