package pers.reid.bigdata.www.dga.meta.service;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.thrift.TException;
import pers.reid.bigdata.www.dga.meta.bean.TableMetaInfo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 元数据表 服务类
 * </p>
 * @author reid
 * @since 2024-03-15
 */

public interface TableMetaInfoService extends IService<TableMetaInfo> {
    public void init(String databaseName, String assessDate);
}
