package pers.reid.bigdata.www.dga.meta.bean.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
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
 * 元数据表
 * </p>
 *
 * @author reid
 * @since 2024-03-15
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("table_meta_info")
public class TableMetaInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField(exist = false)
    private TableMetaInfoExtra tableMetaInfoExtra;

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
     * 字段名json ( 来源:hive)
     */
    @JsonProperty(value = "colNameJson")
    private String colNameJson;

    /**
     * 分区字段名json( 来源:hive)
     */
    @JsonProperty(value = "partitionColNameJson")
    private String partitionColNameJson;

    /**
     * hdfs所属人 ( 来源:hive)
     */
    @JsonProperty(value = "tableFsOwner")
    private String tableFsOwner;

    /**
     * 参数信息 ( 来源:hive)
     */
    @JsonProperty(value = "tableParametersJson")
    private String tableParametersJson;

    /**
     * 表备注 ( 来源:hive)
     */
    @JsonProperty(value = "tableComment")
    private String tableComment;

    /**
     * hdfs路径 ( 来源:hive)
     */
    @JsonProperty(value = "tableFsPath")
    private String tableFsPath;

    /**
     * 输入格式( 来源:hive)
     */
    @JsonProperty(value = "tableInputFormat")
    private String tableInputFormat;

    /**
     * 输出格式 ( 来源:hive)
     */
    @JsonProperty(value = "tableOutputFormat")
    private String tableOutputFormat;

    /**
     * 行格式 ( 来源:hive)
     */
    @JsonProperty(value = "tableRowFormatSerde")
    private String tableRowFormatSerde;

    /**
     * 表创建时间 ( 来源:hive)
     */
    @JsonProperty(value = "tableCreateTime")
    private Date tableCreateTime;

    /**
     * 表类型 ( 来源:hive)
     */
    @JsonProperty(value = "tableType")
    private String tableType;

    /**
     * 分桶列 ( 来源:hive)
     */
    @JsonProperty(value = "tableBucketColsJson")
    private String tableBucketColsJson;

    /**
     * 分桶个数 ( 来源:hive)
     */
    @JsonProperty(value = "tableBucketNum")
    private Long tableBucketNum;

    /**
     * 排序列 ( 来源:hive)
     */
    @JsonProperty(value = "tableSortColsJson")
    private String tableSortColsJson;

    /**
     * 数据量大小 ( 来源:hdfs)
     */
    @JsonProperty(value = "tableSize")
    private Long tableSize = 0L;

    /**
     * 所有副本数据总量大小  ( 来源:hdfs)
     */
    @JsonProperty(value = "tableTotalSize")
    private Long tableTotalSize = 0L;

    /**
     * 最后修改时间   ( 来源:hdfs)
     */
    @JsonProperty(value = "tableLastModifyTime")
    private Date tableLastModifyTime;

    /**
     * 最后访问时间   ( 来源:hdfs)
     */
    @JsonProperty(value = "tableLastAccessTime")
    private Date tableLastAccessTime;

    /**
     * 当前文件系统容量   ( 来源:hdfs)
     */
    @JsonProperty(value = "fsCapcitySize")
    private Long fsCapcitySize;

    /**
     * 当前文件系统使用量   ( 来源:hdfs)
     */
    @JsonProperty(value = "fsUsedSize")
    private Long fsUsedSize;

    /**
     * 当前文件系统剩余量   ( 来源:hdfs)
     */
    @JsonProperty(value = "fsRemainSize")
    private Long fsRemainSize;

    /**
     * 考评日期 
     */
    @JsonProperty(value = "assessDate")
    private String assessDate;

    /**
     * 创建时间 (自动生成)
     */
    @JsonProperty(value = "createTime")
    private Date createTime;

    /**
     * 更新时间  (自动生成)
     */
    @JsonProperty(value = "updateTime")
    private Date updateTime;


}
