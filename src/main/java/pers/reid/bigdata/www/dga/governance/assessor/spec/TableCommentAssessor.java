package pers.reid.bigdata.www.dga.governance.assessor.spec;

import org.springframework.stereotype.Component;
import pers.reid.bigdata.www.dga.governance.assessor.Assessor;
import pers.reid.bigdata.www.dga.governance.assessor.ScoreInfo;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceMetric;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;

import java.math.BigDecimal;

@Component("TABLE_COMMENT")
public class TableCommentAssessor extends Assessor {
    @Override
    public ScoreInfo run(String assessDate, TableMetaInfo table, GovernanceMetric metric) {
        String tableComment = table.getTableComment();

        ScoreInfo scoreInfo = new ScoreInfo(BigDecimal.TEN, null, null);
        if (tableComment == null || tableComment.trim().isEmpty()) {
            scoreInfo.setProblem("没有设置表备注");
            scoreInfo.setScore(BigDecimal.ZERO);
        }
        return scoreInfo;
    }
}
