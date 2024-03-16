package pers.reid.bigdata.www.dga.governance.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceMetric;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 考评指标参数表 Mapper 接口
 * </p>
 *
 * @author reid
 * @since 2024-03-16
 */
@Mapper
@DS("dga")
public interface GovernanceMetricMapper extends BaseMapper<GovernanceMetric> {

}
