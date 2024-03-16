package pers.reid.bigdata.www.dga.meta.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 元数据表 Mapper 接口
 * </p>
 * @author reid
 * @since 2024-03-15
 */
@Mapper
@DS("dga")
public interface TableMetaInfoMapper extends BaseMapper<TableMetaInfo> {

}
