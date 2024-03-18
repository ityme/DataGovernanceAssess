package pers.reid.bigdata.www.dga.governance.assessor.spec;

import org.springframework.stereotype.Component;
import pers.reid.bigdata.www.dga.constant.Const;
import pers.reid.bigdata.www.dga.governance.assessor.BaseAssessor;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceAssessDetail;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceMetric;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;

import java.math.BigDecimal;


@Component("BUSI_OWNER")
public class BusiOwnerAssessor extends BaseAssessor {
    @Override
    public GovernanceAssessDetail run(String assessDate, TableMetaInfo table, GovernanceMetric metric, GovernanceAssessDetail note) {
        String busiOwnerUserName = table.getTableMetaInfoExtra().getBusiOwnerUserName();
        if (busiOwnerUserName == null || Const.BUSI_OWNER_UNSET.equals(busiOwnerUserName)) {
            note.setAssessScore(BigDecimal.ZERO);
            note.setAssessProblem("未设定业务负责人");
        }
        return note;
    }
}
