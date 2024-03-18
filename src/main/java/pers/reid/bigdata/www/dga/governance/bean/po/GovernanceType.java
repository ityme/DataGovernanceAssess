package pers.reid.bigdata.www.dga.governance.bean.po;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * <p>
 * 治理考评类别权重表
 * </p>
 *
 * @author reid
 * @since 2024-03-16
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("governance_type")
public class GovernanceType implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    @JsonProperty(value = "id")
    private Long id;

    /**
     * 治理项类型编码
     */
    @JsonProperty(value = "typeCode")
    private String typeCode;

    /**
     * 治理项类型描述
     */
    @JsonProperty(value = "typeDesc")
    private String typeDesc;

    /**
     * 治理类型权重
     */
    @JsonProperty(value = "typeWeight")
    private BigDecimal typeWeight;
}
