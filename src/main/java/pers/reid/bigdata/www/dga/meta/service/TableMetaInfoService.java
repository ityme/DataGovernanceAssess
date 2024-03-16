package pers.reid.bigdata.www.dga.meta.service;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import pers.reid.bigdata.www.dga.meta.bean.qo.TableMetaInfoQo;

import java.util.List;

/**
 * <p>
 * 元数据表 服务类
 * </p>
 * @author reid
 * @since 2024-03-15
 */

@DS("dga")
public interface TableMetaInfoService extends IService<TableMetaInfo> {
    //NOTE 初始化,提取元数据
    // 指定库, 指定考评日期. 支持指定日期进行考评分析
    // assessDate: "2022-06-08", "all", "between 2022-06-08 and 2022-06-09"
    void init(String dbName, String assessDate);

    List<TableMetaInfo> getTableMetaInfoList(TableMetaInfoQo q);
    Long getTotalCount(TableMetaInfoQo q);

    List<TableMetaInfo> getJoinInfoList(String assessDate);


}
