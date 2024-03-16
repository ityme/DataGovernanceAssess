package pers.reid.bigdata.www.dga.governance.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceAssessDetail;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 治理考评结果明细 Mapper 接口
 * </p>
 *
 * @author reid
 * @since 2024-03-16
 */
@Mapper
@DS("dga")
public interface GovernanceAssessDetailMapper extends BaseMapper<GovernanceAssessDetail> {

}
