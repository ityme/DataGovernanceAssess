package pers.reid.bigdata.www.dga.governance.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 治理考评类别权重表 Mapper 接口
 * </p>
 *
 * @author reid
 * @since 2024-03-16
 */
@Mapper
@DS("dga")
public interface GovernanceTypeMapper extends BaseMapper<GovernanceType> {

}
