package pers.reid.bigdata.www.dga.governance.service;

import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceAssessDetail;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 治理考评结果明细 服务类
 * </p>
 *
 * @author reid
 * @since 2024-03-16
 */
public interface GovernanceAssessDetailService extends IService<GovernanceAssessDetail> {

    // 核心考评方法
    void mainAssess(String assessDate);
}
