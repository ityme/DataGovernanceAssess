package pers.reid.bigdata.www.dga.meta.service;

import com.baomidou.dynamic.datasource.annotation.DS;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfoExtra;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 元数据表附加信息 服务类
 * </p>
 *
 * @author reid
 * @since 2024-03-15
 */

@DS("dga")
public interface TableMetaInfoExtraService extends IService<TableMetaInfoExtra> {
    // 初始化表辅助信息, 每张表的辅助信息只需要初始化一次. 因为主要是一些默认值
    void init(List<TableMetaInfo> tableMetaInfoList);
}
