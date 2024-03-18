package pers.reid.bigdata.www.dga.governance.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import pers.reid.bigdata.www.dga.governance.assessor.GetAssessor;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceAssessDetail;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceMetric;
import pers.reid.bigdata.www.dga.governance.mapper.GovernanceAssessDetailMapper;
import pers.reid.bigdata.www.dga.governance.service.GovernanceAssessDetailService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import pers.reid.bigdata.www.dga.governance.service.GovernanceMetricService;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfoExtra;
import pers.reid.bigdata.www.dga.meta.service.TableMetaInfoExtraService;
import pers.reid.bigdata.www.dga.meta.service.TableMetaInfoService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 治理考评结果明细 服务实现类
 * </p>
 * @author reid
 * @since 2024-03-16
 */
@Service
@DS("dga")
public class GovernanceAssessDetailServiceImpl extends ServiceImpl<GovernanceAssessDetailMapper,
        GovernanceAssessDetail> implements GovernanceAssessDetailService {

    @Autowired
    private TableMetaInfoService tableMetaInfoService;

    @Autowired
    private TableMetaInfoExtraService tableMetaInfoExtraService;

    @Autowired
    private GovernanceMetricService governanceMetricService;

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
        // NOTE 1. 获取所有待考评的表
        // 基本逻辑: 在sql中将 info & extra 两个表join
        List<TableMetaInfo> infos =
                tableMetaInfoService.lambdaQuery().eq(TableMetaInfo::getAssessDate, assessDate).list();
        List<TableMetaInfoExtra> extras = tableMetaInfoExtraService.list();

        HashMap<String, TableMetaInfoExtra> map = new HashMap<>(extras.size());
        for (TableMetaInfoExtra extra : extras) {
            map.put(extra.getSchemaName() + ":" + extra.getTableName(), extra);
        }

        for (TableMetaInfo info : infos) {
            info.setTableMetaInfoExtra(map.get(info.getSchemaName() + ":" + info.getTableName()));
        }

        // NOTE 2. 获取所有指标
        List<GovernanceMetric> metrics = governanceMetricService.lambdaQuery().eq(GovernanceMetric::getIsDisabled, "0"
        ).list();
        // TODO
        // NOTE 3. 根据不同的考评指标, 选择不同的考评函数/类/方法
        //       以考评类为例, 需要先去实现考评类



        // NOTE 4. 每张表每个指标逐一考评， 得到考评明细结果

        // 0. 幂等处理， 删除当前考评日期对应的考评结果
        // with ERROR.
        // remove(lambdaQuery().eq(GovernanceAssessDetail::getAssessDate, assessDate));
        remove(new QueryWrapper<GovernanceAssessDetail>().eq("assess_date", assessDate));

        ArrayList<GovernanceAssessDetail> notes = new ArrayList<>(infos.size() * metrics.size());
        for (TableMetaInfo info : infos) {
            for (GovernanceMetric metric : metrics) {
                GovernanceAssessDetail note = GetAssessor.get(metric.getMetricCode()).doAssess(
                        assessDate, info,
                        metric, new GovernanceAssessDetail());
                notes.add(note);
            }
        }
        saveBatch(notes);
    }
}
