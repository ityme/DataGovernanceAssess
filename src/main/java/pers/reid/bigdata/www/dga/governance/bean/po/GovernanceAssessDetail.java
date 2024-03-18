package pers.reid.bigdata.www.dga.governance.bean.po;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * <p>
 * 治理考评结果明细
 * </p>
 *
 * @author reid
 * @since 2024-03-16
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("governance_assess_detail")
public class GovernanceAssessDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    @JsonProperty(value = "id")
    private Long id;

    /**
     * 考评日期
     */
    @JsonProperty(value = "assessDate")
    private String assessDate;

    /**
     * 表名
     */
    @JsonProperty(value = "tableName")
    private String tableName;

    /**
     * 库名
     */
    @JsonProperty(value = "schemaName")
    private String schemaName;

    /**
     * 指标项id
     */
    @JsonProperty(value = "metricId")
    private String metricId;

    /**
     * 指标项名称
     */
    @JsonProperty(value = "metricName")
    private String metricName;

    /**
     * 治理类型
     */
    @JsonProperty(value = "governanceType")
    private String governanceType;

    /**
     * 技术负责人
     */
    @JsonProperty(value = "tecOwner")
    private String tecOwner;

    /**
     * 考评得分
     */
    @JsonProperty(value = "assessScore")
    private BigDecimal assessScore;

    /**
     * 考评问题项
     */
    @JsonProperty(value = "assessProblem")
    private String assessProblem;

    /**
     * 考评备注
     */
    @JsonProperty(value = "assessComment")
    private String assessComment;

    /**
     * 考评是否异常
     */
    @JsonProperty(value = "isAssessException")
    private String isAssessException;

    /**
     * 异常信息
     */
    @JsonProperty(value = "assessExceptionMsg")
    private String assessExceptionMsg;

    /**
     * 治理处理路径
     */
    @JsonProperty(value = "governanceUrl")
    private String governanceUrl;

    /**
     * 创建日期
     */
    @JsonProperty(value = "createTime")
    private Date createTime;
}
