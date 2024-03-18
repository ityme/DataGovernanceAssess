package pers.reid.bigdata.www.dga.governance.assessor.spec;

import org.springframework.stereotype.Component;
import pers.reid.bigdata.www.dga.constant.Const;
import pers.reid.bigdata.www.dga.governance.assessor.Assessor;
import pers.reid.bigdata.www.dga.governance.assessor.ScoreInfo;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceMetric;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;

import java.math.BigDecimal;


@Component("BUSI_OWNER")
public class BusiOwnerAssessor extends Assessor {
    @Override
    public ScoreInfo run(String assessDate, TableMetaInfo table, GovernanceMetric metric) {
        ScoreInfo scoreInfo = new ScoreInfo(BigDecimal.TEN, null, null);
        String busiOwnerUserName = table.getTableMetaInfoExtra().getBusiOwnerUserName();
        if (busiOwnerUserName == null || Const.BUSI_OWNER_UNSET.equals(busiOwnerUserName)) {
            scoreInfo.setScore(BigDecimal.ZERO);
            scoreInfo.setProblem("未设定业务负责人");
        }
        return scoreInfo;
    }
}
