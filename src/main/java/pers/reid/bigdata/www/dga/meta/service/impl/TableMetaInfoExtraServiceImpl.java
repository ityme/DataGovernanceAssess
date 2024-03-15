package pers.reid.bigdata.www.dga.meta.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import pers.reid.bigdata.www.dga.constant.Const;
import pers.reid.bigdata.www.dga.meta.bean.TableMetaInfo;
import pers.reid.bigdata.www.dga.meta.bean.TableMetaInfoExtra;
import pers.reid.bigdata.www.dga.meta.mapper.TableMetaInfoExtraMapper;
import pers.reid.bigdata.www.dga.meta.service.TableMetaInfoExtraService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 元数据表附加信息 服务实现类
 * </p>
 * @author reid
 * @since 2024-03-15
 */
@Service
@DS("dga")
public class TableMetaInfoExtraServiceImpl extends ServiceImpl<TableMetaInfoExtraMapper, TableMetaInfoExtra> implements TableMetaInfoExtraService {

    private String getTableLevelByName(String tableName) {
        if (tableName.startsWith("ods")) {
            return Const.DW_LEVEL_ODS;
        } else if (tableName.startsWith("dwd")) {
            return Const.DW_LEVEL_DWD;
        } else if (tableName.startsWith("dim")) {
            return Const.DW_LEVEL_DIM;
        } else if (tableName.startsWith("dws")) {
            return Const.DW_LEVEL_DWS;
        } else if (tableName.startsWith("ads")) {
            return Const.DW_LEVEL_ADS;
        } else if (tableName.startsWith("dm")) {
            return Const.DW_LEVEL_DM;
        } else {
            return Const.DW_LEVEL_OTHER;
        }

    }

    private TableMetaInfoExtra extraInfoParser(TableMetaInfo info) {
        TableMetaInfoExtra extra = new TableMetaInfoExtra();
        extra.setSchemaName(info.getSchemaName());
        extra.setTableName(info.getTableName());
        extra.setTecOwnerUserName(Const.TEC_OWNER_UNSET);
        extra.setBusiOwnerUserName(Const.BUSI_OWNER_UNSET);

        extra.setLifecycleType(Const.LIFECYCLE_TYPE_UNSET);
        extra.setLifecycleDays(-1L);
        extra.setSecurityLevel(Const.SECURITY_LEVEL_UNSET);
        extra.setDwLevel(getTableLevelByName(info.getTableName()));

        extra.setCreateTime(new Date());
        extra.setUpdateTime(extra.getCreateTime());
        return extra;
    }

    @Override
    public void init(List<TableMetaInfo> tableMetaInfoList) {
        ArrayList<TableMetaInfoExtra> buff = new ArrayList<TableMetaInfoExtra>(tableMetaInfoList.size()) ;
        for (TableMetaInfo info : tableMetaInfoList) {
            if (null != lambdaQuery().eq(TableMetaInfoExtra::getSchemaName, info.getSchemaName()).eq(TableMetaInfoExtra::getTableName, info.getTableName()).one()) {
                continue;
            }
            buff.add( extraInfoParser(info));
        }
        // Fixme BUG ERROR LOW
        // this.remove(new QueryWrapper<TableMetaInfoExtra>().eq("assess_date", assessDate));
        this.saveBatch(buff);
    }
}
