CREATE DATABASE IF NOT EXISTS dga DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE dga;


CREATE TABLE IF NOT EXISTS table_meta_info
(id                      BIGINT AUTO_INCREMENT COMMENT '表id' PRIMARY KEY,
 table_name              VARCHAR(200)  NULL COMMENT '表名',
 schema_name             VARCHAR(200)  NULL COMMENT '库名',
 col_name_json           VARCHAR(2000) NULL COMMENT '字段名json ( 来源:hive)',
 partition_col_name_json VARCHAR(4000) NULL COMMENT '分区字段名json( 来源:hive)',
 table_fs_owner          VARCHAR(200)  NULL COMMENT 'hdfs所属人 ( 来源:hive)',
 table_parameters_json   VARCHAR(2000) NULL COMMENT '参数信息 ( 来源:hive)',
 table_comment           VARCHAR(200)  NULL COMMENT '表备注 ( 来源:hive)',
 table_fs_path           VARCHAR(200)  NULL COMMENT 'hdfs路径 ( 来源:hive)',
 table_input_format      VARCHAR(200)  NULL COMMENT '输入格式( 来源:hive)',
 table_output_format     VARCHAR(200)  NULL COMMENT '输出格式 ( 来源:hive)',
 table_row_format_serde  VARCHAR(200)  NULL COMMENT '行格式 ( 来源:hive)',
 table_create_time       DATETIME      NULL COMMENT '表创建时间 ( 来源:hive)',
 table_type              VARCHAR(200)  NULL COMMENT '表类型 ( 来源:hive)',
 table_bucket_cols_json  VARCHAR(200)  NULL COMMENT '分桶列 ( 来源:hive)',
 table_bucket_num        BIGINT        NULL COMMENT '分桶个数 ( 来源:hive)',
 table_sort_cols_json    VARCHAR(200)  NULL COMMENT '排序列 ( 来源:hive)',
 table_size              BIGINT        NULL COMMENT '数据量大小 ( 来源:hdfs)',
 table_total_size        BIGINT        NULL COMMENT '所有副本数据总量大小  ( 来源:hdfs)',
 table_last_modify_time  DATETIME      NULL COMMENT '最后修改时间   ( 来源:hdfs)',
 table_last_access_time  DATETIME      NULL COMMENT '最后访问时间   ( 来源:hdfs)',
 fs_capcity_size         BIGINT        NULL COMMENT '当前文件系统容量   ( 来源:hdfs)',
 fs_used_size            BIGINT        NULL COMMENT '当前文件系统使用量   ( 来源:hdfs)',
 fs_remain_size          BIGINT        NULL COMMENT '当前文件系统剩余量   ( 来源:hdfs)',
 assess_date             VARCHAR(10)   NULL COMMENT '考评日期 ',
 create_time             DATETIME      NULL COMMENT '创建时间 (自动生成)',
 update_time             DATETIME      NULL COMMENT '更新时间  (自动生成)',
 CONSTRAINT table_meta_info_pk
   UNIQUE (table_name, schema_name, assess_date))
  COMMENT '元数据表';


CREATE TABLE IF NOT EXISTS dga.table_meta_info_extra
(id                   BIGINT AUTO_INCREMENT COMMENT '表id'
   PRIMARY KEY,
 table_name           VARCHAR(200) NULL COMMENT '表名',
 schema_name          VARCHAR(200) NULL COMMENT '库名',
 tec_owner_user_name  VARCHAR(20)  NULL COMMENT '技术负责人',
 busi_owner_user_name VARCHAR(20)  NULL COMMENT '业务负责人',
 lifecycle_type       VARCHAR(20)  NULL COMMENT '存储周期类型',
 lifecycle_days       BIGINT       NULL COMMENT '生命周期(天)',
 security_level       VARCHAR(20)  NULL COMMENT '安全级别',
 dw_level             VARCHAR(20)  NULL COMMENT '数仓所在层级(ODSDWDDIMDWSADS) ( 来源: 附加)',
 create_time          DATETIME     NULL COMMENT '创建时间 (自动生成)',
 update_time          DATETIME     NULL COMMENT '更新时间 (自动生成)',
 CONSTRAINT table_meta_info_extra_pk
   UNIQUE (table_name, schema_name))
  COMMENT '元数据表附加信息';



CREATE TABLE IF NOT EXISTS governance_metric
(id                 BIGINT AUTO_INCREMENT COMMENT 'id'
   PRIMARY KEY,
 metric_name        VARCHAR(200)  NULL COMMENT '指标名称',
 metric_code        VARCHAR(200)  NULL COMMENT '指标编码',
 metric_desc        VARCHAR(2000) NULL COMMENT '指标描述',
 governance_type    VARCHAR(20)   NULL COMMENT '治理类型',
 metric_params_json VARCHAR(2000) NULL COMMENT '指标参数',
 governance_url     VARCHAR(500)  NULL COMMENT '治理连接',
 skip_assess_tables VARCHAR(2000) NULL COMMENT '跳过考评的表名(多表逗号分割)',
 is_disabled        VARCHAR(1)    NULL COMMENT '是否启用')
  COMMENT '考评指标参数表';

CREATE TABLE IF NOT EXISTS governance_type
(id          BIGINT NOT NULL AUTO_INCREMENT COMMENT 'id',
 type_code   VARCHAR(200)   DEFAULT NULL COMMENT '治理项类型编码',
 type_desc   VARCHAR(2000)  DEFAULT NULL COMMENT '治理项类型描述',
 type_weight DECIMAL(10, 2) DEFAULT NULL COMMENT '治理类型权重',
 PRIMARY KEY (id)) ENGINE = InnoDB
                   AUTO_INCREMENT = 6
                   DEFAULT CHARSET = utf8mb4 COMMENT ='治理考评类别权重表';


CREATE TABLE IF NOT EXISTS governance_assess_detail
(id                   BIGINT NOT NULL AUTO_INCREMENT COMMENT 'id',
 assess_date          VARCHAR(20)    DEFAULT NULL COMMENT '考评日期',
 table_name           VARCHAR(200)   DEFAULT NULL COMMENT '表名',
 schema_name          VARCHAR(200)   DEFAULT NULL COMMENT '库名',
 metric_id            VARCHAR(200)   DEFAULT NULL COMMENT '指标项id',
 metric_name          VARCHAR(200)   DEFAULT NULL COMMENT '指标项名称',
 governance_type      VARCHAR(200)   DEFAULT NULL COMMENT '治理类型',
 tec_owner            VARCHAR(200)   DEFAULT NULL COMMENT '技术负责人',
 assess_score         DECIMAL(10, 2) DEFAULT NULL COMMENT '考评得分',
 assess_problem       VARCHAR(2000)  DEFAULT NULL COMMENT '考评问题项',
 assess_comment       VARCHAR(2000)  DEFAULT NULL COMMENT '考评备注',
 is_assess_exception  VARCHAR(1)     DEFAULT '0' COMMENT '考评是否异常',
 assess_exception_msg VARCHAR(2000)  DEFAULT NULL COMMENT '异常信息',
 governance_url       VARCHAR(2000)  DEFAULT NULL COMMENT '治理处理路径',
 create_time          DATETIME       DEFAULT NULL COMMENT '创建日期',
 PRIMARY KEY (id)) ENGINE = InnoDB
                   DEFAULT CHARSET = utf8mb4 COMMENT ='治理考评结果明细';