package pers.reid.bigdata.www.dga.meta.bean.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * <p>
 * 元数据表附加信息
 * </p>
 *
 * @author reid
 * @since 2024-03-15
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("table_meta_info_extra")
public class TableMetaInfoExtra implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 表id
     */
    @TableId(value = "id", type = IdType.AUTO)
    @JsonProperty(value = "id")
    private Long id;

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
     * 技术负责人
     */
    @JsonProperty(value = "tecOwnerUserName")
    private String tecOwnerUserName;

    /**
     * 业务负责人
     */
    @JsonProperty(value = "busiOwnerUserName")
    private String busiOwnerUserName;

    /**
     * 存储周期类型
     */
    @JsonProperty(value = "lifecycleType")
    private String lifecycleType;

    /**
     * 生命周期(天)
     */
    @JsonProperty(value = "lifecycleDays")
    private Long lifecycleDays;

    /**
     * 安全级别
     */
    @JsonProperty(value = "securityLevel")
    private String securityLevel;

    /**
     * 数仓所在层级(ODSDWDDIMDWSADS) ( 来源: 附加)
     */
    @JsonProperty(value = "dwLevel")
    private String dwLevel;

    /**
     * 创建时间 (自动生成)
     */
    @JsonProperty(value = "createTime")
    private Date createTime;

    /**
     * 更新时间 (自动生成)
     */
    @JsonProperty(value = "updateTime")
    private Date updateTime;
}
