package pers.reid.bigdata.www.dga.governance.security;

import org.springframework.stereotype.Component;
import pers.reid.bigdata.www.dga.constant.Const;
import pers.reid.bigdata.www.dga.governance.assessor.Assessor;
import pers.reid.bigdata.www.dga.governance.assessor.ScoreInfo;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceMetric;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;

import java.math.BigDecimal;

@Component("TABLE_SECURITY")
public class TableSecurityAssessor extends Assessor {
    @Override
    public ScoreInfo run(String assessDate, TableMetaInfo table, GovernanceMetric metric) {
        String securityLevel = table.getTableMetaInfoExtra().getSecurityLevel();

        ScoreInfo scoreInfo = new ScoreInfo(BigDecimal.TEN, null, null);
        if (securityLevel == null || Const.SECURITY_LEVEL_UNSET.equals(securityLevel)) {
            scoreInfo.setScore(BigDecimal.ZERO);
            scoreInfo.setProblem("未设定安全级别");
        }
        return scoreInfo;
    }
}
