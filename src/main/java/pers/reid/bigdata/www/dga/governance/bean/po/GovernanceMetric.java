package pers.reid.bigdata.www.dga.governance.bean.po;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * <p>
 * 考评指标参数表
 * </p>
 *
 * @author reid
 * @since 2024-03-16
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("governance_metric")
public class GovernanceMetric implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    @JsonProperty(value = "id")
    private Long id;

    /**
     * 指标名称
     */
    @JsonProperty(value = "metricName")
    private String metricName;

    /**
     * 指标编码
     */
    @JsonProperty(value = "metricCode")
    private String metricCode;

    /**
     * 指标描述
     */
    @JsonProperty(value = "metricDesc")
    private String metricDesc;

    /**
     * 治理类型
     */
    @JsonProperty(value = "governanceType")
    private String governanceType;

    /**
     * 指标参数
     */
    @JsonProperty(value = "metricParamsJson")
    private String metricParamsJson;

    /**
     * 治理连接
     */
    @JsonProperty(value = "governanceUrl")
    private String governanceUrl;

    /**
     * 跳过考评的表名(多表逗号分割)
     */
    @JsonProperty(value = "skipAssessTables")
    private String skipAssessTables;

    /**
     * 是否启用
     */
    @JsonProperty(value = "isDisabled")
    private String isDisabled;
}
