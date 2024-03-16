package pers.reid.bigdata.www.dga.governance.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceAssessDetail;
import pers.reid.bigdata.www.dga.governance.mapper.GovernanceAssessDetailMapper;
import pers.reid.bigdata.www.dga.governance.service.GovernanceAssessDetailService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import pers.reid.bigdata.www.dga.meta.mapper.TableMetaInfoMapper;
import pers.reid.bigdata.www.dga.meta.service.TableMetaInfoExtraService;
import pers.reid.bigdata.www.dga.meta.service.TableMetaInfoService;
import pers.reid.bigdata.www.dga.meta.service.impl.TableMetaInfoServiceImpl;

/**
 * <p>
 * 治理考评结果明细 服务实现类
 * </p>
 * @author reid
 * @since 2024-03-16
 */
@Service
public class GovernanceAssessDetailServiceImpl extends ServiceImpl<GovernanceAssessDetailMapper,
        GovernanceAssessDetail> implements GovernanceAssessDetailService {

    @Autowired
    private TableMetaInfoService tableMetaInfoService;

    @Autowired
    private TableMetaInfoExtraService tableMetaInfoExtraService;

    /**
     * 核心考评方法
     * assessDate 考评日期
     * <p>
     * 1. 获取所有待考评的表
     * <p>
     * 2. 获取所有指标
     * <p>
     * 3. 每张表每个指标逐一考评， 得到考评明细结果
     * <p>
     * 4. 批量写入到表中
     */
    @Override
    public void mainAssess(String assessDate) {
    // 基本逻辑: 在sql中将 info & extra 两个表join
        System.out.println(tableMetaInfoService.getJoinInfoList(assessDate));
    }
}
