package pers.reid.bigdata.www.dga.meta.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.support.spring.PropertyPreFilters;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.SneakyThrows;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import org.apache.hadoop.hive.conf.HiveConf;
import org.apache.hadoop.hive.metastore.HiveMetaStoreClient;
import org.apache.hadoop.hive.metastore.IMetaStoreClient;
import org.apache.hadoop.hive.metastore.api.MetaException;
import org.apache.hadoop.hive.metastore.api.Table;
import org.apache.hadoop.hive.metastore.conf.MetastoreConf;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;
import pers.reid.bigdata.www.dga.meta.bean.qo.TableMetaInfoQo;
import pers.reid.bigdata.www.dga.meta.mapper.TableMetaInfoMapper;
import pers.reid.bigdata.www.dga.meta.service.TableMetaInfoExtraService;
import pers.reid.bigdata.www.dga.meta.service.TableMetaInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import pers.reid.bigdata.www.dga.util.SqlUtils;

import javax.annotation.PostConstruct;
import java.net.URI;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 元数据表 服务实现类
 * </p>
 * @author reid
 * @since 2024-03-15
 */
@Service
@DS("dga")
public class TableMetaInfoServiceImpl extends ServiceImpl<TableMetaInfoMapper, TableMetaInfo> implements TableMetaInfoService {
    // 1. 从Hive提取元数据
    // 2. 从HDFS提取元数据
    // 3. 将读到的元数据写入MySQL - table_meta_info
    // 4. 将一些元数据的辅助信息写入MySQL - table_meta_info_extra
    // 4. 基于MySQL中的元数据信息进行考评分析
    // 5. 考评结果写入数据库

    @Autowired
    private TableMetaInfoExtraService tableMetaInfoExtraService;

    // 从配置文件中读取配置，赋值到属性上
    @Value("${custom.hive.metastore.uris}")
    String hiveMetastoreUris;

    private IMetaStoreClient hiveClient;

    @Value("${custom.hdfs.uris}")
    String hdfsUris;

    /**
     * 创建MetaStoreClient
     */
    @PostConstruct
    public IMetaStoreClient getHiveClient() {
        HiveConf hiveConf = new HiveConf();
        MetastoreConf.setVar(hiveConf, MetastoreConf.ConfVars.THRIFT_URIS, hiveMetastoreUris);
        try {
            return new HiveMetaStoreClient(hiveConf);
        } catch (MetaException e) {
            throw new RuntimeException("获取Hive客户端失败 Error: " + e);
        }
    }

    @SneakyThrows
    private TableMetaInfo tableParser(String dbName, String tableName, String assessDate) {
        Table table = hiveClient.getTable(dbName, tableName);
        TableMetaInfo info = new TableMetaInfo();
        info.setAssessDate(assessDate);
        info.setCreateTime(new Date());
        info.setUpdateTime(info.getCreateTime());
        info.setSchemaName(table.getDbName());
        info.setTableName(table.getTableName());
        info.setColNameJson(JSON.toJSONString(table.getSd().getCols(), new PropertyPreFilters().addFilter("comment",
                "name", "type")));  // 多列存成一个一个json
        info.setPartitionColNameJson(JSON.toJSONString(table.getPartitionKeys(), new PropertyPreFilters().addFilter(
                "comment", "name", "type")));
        info.setTableFsOwner(table.getOwner());
        info.setTableParametersJson(JSON.toJSONString(table.getParameters()));
        info.setTableComment(table.getParameters().get("comment"));
        info.setTableFsPath(table.getSd().getLocation());
        info.setTableInputFormat(table.getSd().getInputFormat());
        info.setTableOutputFormat(table.getSd().getOutputFormat());
        info.setTableRowFormatSerde(table.getSd().getSerdeInfo().getSerializationLib());
        info.setTableCreateTime(new Date(table.getCreateTime() * 1000L));
        info.setTableType(table.getTableType());
        info.setTableBucketNum((long) table.getSd().getNumBuckets());
        if (info.getTableBucketNum() != -1L) {
            // -1:表示没有分桶
            info.setTableBucketColsJson(JSON.toJSONString(table.getSd().getBucketCols()));
            info.setTableSortColsJson(JSON.toJSONString(table.getSd().getSortCols()));
        }

        return hdfsParser(info);

    }

    @SneakyThrows
    private TableMetaInfo hdfsParser(TableMetaInfo info) {
        FileSystem fs = FileSystem.get(new URI(hdfsUris), new Configuration(), info.getTableFsOwner());
        // fds 文档描述符列表, 指定路径下的所有内容(目录+文件)

        info.setFsCapcitySize(fs.getStatus().getCapacity());
        info.setFsUsedSize(fs.getStatus().getUsed());
        info.setFsRemainSize(fs.getStatus().getRemaining());

        // 如果是文件, 获取 文件大小 | 最后访问时间 | 最后修改时间
        // 如果是目录, 进入其中, 获取所有内容
        RemoteIterator<LocatedFileStatus> iterator = fs.listFiles(new Path(info.getTableFsPath()), true);
        while (iterator.hasNext()) {
            LocatedFileStatus f = iterator.next();
            info.setTableSize(info.getTableSize() + f.getLen());
            info.setTableTotalSize(info.getTableTotalSize() + f.getLen() * f.getReplication());
            info.setTableSize(info.getTableSize() + f.getLen());
            info.setTableSize(info.getTableSize() + f.getLen());

            info.setTableLastAccessTime(new Date(Math.max(or(info.getTableLastAccessTime(), new Date(0L)).getTime(),
                    f.getAccessTime())));
            info.setTableLastModifyTime(new Date(Math.max(or(info.getTableLastModifyTime(), new Date(0L)).getTime(),
                    f.getModificationTime())));
        }
        return info;
    }

    public static <T> T or(T a, T b) {
        if (a != null) {
            return a;
        } else {
            return b;
        }
    }

    @SneakyThrows
    @Override
    public void init(String dbName, String assessDate) {
        hiveClient = getHiveClient();
        List<String> tables = hiveClient.getAllTables(dbName);
        ArrayList<TableMetaInfo> buff = new ArrayList<>(tables.size());
        for (String table : tables) {
            buff.add(tableParser(dbName, table, assessDate));
        }

        // Fixme BUG ERROR LOW
        this.remove(new QueryWrapper<TableMetaInfo>().eq("assess_date", assessDate));
        this.saveBatch(buff);
        tableMetaInfoExtraService.init(buff);
    }


    public List<TableMetaInfo> getTableMetaInfoList(TableMetaInfoQo q) {
        // 因为条件是动态的， 需要在service中提前对sql进行处理
        StringBuilder sqlBuilder = new StringBuilder("SELECT \n" + "ti.id , " + "ti.table_name, ti.schema_name, ti" +
                ".table_size , ti.table_total_size , ti.table_comment ,\n" + "ti.table_last_modify_time ,ti" +
                ".table_last_access_time , \n" + "te.tec_owner_user_name , te.busi_owner_user_name \n" + "FROM " +
                "table_meta_info ti \n" + "JOIN  table_meta_info_extra te \n" + "ON  ti.schema_name = te.schema_name " +
                "AND ti.table_name = te.table_name \n" + "WHERE ti.assess_date = ( SELECT MAX(assess_date) FROM " +
                "table_meta_info ) ");

        // 条件: schemaName
        if (q.getSchemaName() != null && !q.getSchemaName().trim().isEmpty()) {
            sqlBuilder.append(" AND ti.schema_name = '" + SqlUtils.filterUnsafeSql(q.getSchemaName()) + "'");
        }
        // 条件: tableName
        if (q.getTableName() != null && !q.getTableName().trim().isEmpty()) {
            sqlBuilder.append(" AND ti.table_name like '%" + SqlUtils.filterUnsafeSql(q.getTableName()) + "%'");
        }
        // 条件: dwLevel
        if (q.getDwLevel() != null && !q.getDwLevel().trim().isEmpty()) {
            sqlBuilder.append(" AND te.dw_level = '" + SqlUtils.filterUnsafeSql(q.getDwLevel()) + "'");
        }

        // 分页
        sqlBuilder.append(" limit " + (q.getPageNo() - 1) * q.getPageSize() + " , " + q.getPageSize());


        return this.getBaseMapper().pageListQuery(sqlBuilder.toString());
    }


    public Long getTotalCount(TableMetaInfoQo q) {
                // 因为条件是动态的， 需要在service中提前对sql进行处理
        StringBuilder sqlBuilder = new StringBuilder("SELECT \n" + "count(ti.id)" +   "FROM " +
                "table_meta_info ti \n" + "JOIN  table_meta_info_extra te \n" + "ON  ti.schema_name = te.schema_name " +
                "AND ti.table_name = te.table_name \n" + "WHERE ti.assess_date = ( SELECT MAX(assess_date) FROM " +
                "table_meta_info ) ");

        // 条件: schemaName
        if (q.getSchemaName() != null && !q.getSchemaName().trim().isEmpty()) {
            sqlBuilder.append(" AND ti.schema_name = '" + SqlUtils.filterUnsafeSql(q.getSchemaName()) + "'");
        }
        // 条件: tableName
        if (q.getTableName() != null && !q.getTableName().trim().isEmpty()) {
            sqlBuilder.append(" AND ti.table_name like '%" + SqlUtils.filterUnsafeSql(q.getTableName()) + "%'");
        }
        // 条件: dwLevel
        if (q.getDwLevel() != null && !q.getDwLevel().trim().isEmpty()) {
            sqlBuilder.append(" AND te.dw_level = '" + SqlUtils.filterUnsafeSql(q.getDwLevel()) + "'");
        }

        return this.getBaseMapper().totalCountQuery(sqlBuilder.toString());
    }

    @Override
    public List<TableMetaInfo> getJoinInfoList(String assessDate) {
        return this.getBaseMapper().getJoinInfoList(assessDate);
    }
}