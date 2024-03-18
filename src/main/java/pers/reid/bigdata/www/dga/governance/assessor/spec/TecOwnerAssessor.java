package pers.reid.bigdata.www.dga.governance.assessor.spec;

import org.springframework.stereotype.Component;
import pers.reid.bigdata.www.dga.governance.assessor.Assessor;
import pers.reid.bigdata.www.dga.governance.assessor.ScoreInfo;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceMetric;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;

import java.math.BigDecimal;

@Component("TEC_OWNER")
public class TecOwnerAssessor extends Assessor {

    @Override
    public ScoreInfo run(String assessDate, TableMetaInfo table, GovernanceMetric metric) {
        String tecOwnerUserName = table.getTableMetaInfoExtra().getTecOwnerUserName();
        ScoreInfo scoreInfo = new ScoreInfo(BigDecimal.TEN, null, null);
        if (tecOwnerUserName == null || tecOwnerUserName.trim().isEmpty()) {
            scoreInfo.setProblem("未设定技术负责人");
            scoreInfo.setScore(BigDecimal.ZERO);
        }
        return scoreInfo;
    }
}
