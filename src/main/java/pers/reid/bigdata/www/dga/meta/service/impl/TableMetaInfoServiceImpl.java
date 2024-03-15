package pers.reid.bigdata.www.dga.meta.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.hadoop.hive.conf.HiveConf;
import org.apache.hadoop.hive.metastore.HiveMetaStoreClient;
import org.apache.hadoop.hive.metastore.IMetaStoreClient;
import org.apache.hadoop.hive.metastore.api.MetaException;
import org.apache.hadoop.hive.metastore.api.Table;
import org.apache.hadoop.hive.metastore.conf.MetastoreConf;
import org.apache.thrift.TException;
import org.springframework.beans.factory.annotation.Value;
import pers.reid.bigdata.www.dga.meta.bean.TableMetaInfo;
import pers.reid.bigdata.www.dga.meta.mapper.TableMetaInfoMapper;
import pers.reid.bigdata.www.dga.meta.service.TableMetaInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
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
public class TableMetaInfoServiceImpl extends ServiceImpl<TableMetaInfoMapper, TableMetaInfo> implements TableMetaInfoService {
    IMetaStoreClient hiveClient = null;
    //从配置文件中读取配置，赋值到属性上
    @Value("${custom.hive.metastore.uris}")
    String HiveMetastoreUris = null;

    /**
     * 创建MetaStoreClient
     */
    @PostConstruct
    private void getHiveClient() {
        HiveConf hiveConf = new HiveConf();
        MetastoreConf.setVar(hiveConf, MetastoreConf.ConfVars.THRIFT_URIS, HiveMetastoreUris);
        try {
            hiveClient = new HiveMetaStoreClient(hiveConf);
        } catch (MetaException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void init(String databaseName, String assessDate) {

    }
}