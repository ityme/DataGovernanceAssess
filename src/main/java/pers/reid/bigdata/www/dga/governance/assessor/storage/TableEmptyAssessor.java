package pers.reid.bigdata.www.dga.governance.assessor.storage;

import org.springframework.stereotype.Component;
import pers.reid.bigdata.www.dga.governance.assessor.Assessor;
import pers.reid.bigdata.www.dga.governance.assessor.ScoreInfo;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceMetric;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;

import java.math.BigDecimal;

@Component("TABLE_EMPTY")
public class TableEmptyAssessor extends Assessor {

    @Override
    public ScoreInfo run(String assessDate, TableMetaInfo table, GovernanceMetric metric) {
        // 判断 TableMetaInfo 中的 tableSize 的值是否为 null 或者 等于 0
        Long tableSize = table.getTableSize();

        ScoreInfo scoreInfo = new ScoreInfo(BigDecimal.TEN, null, null);
        if (tableSize == null || tableSize == 0L) {
            scoreInfo.setProblem("表为空");
            scoreInfo.setScore(BigDecimal.ZERO);
        }
        return scoreInfo;
    }
}
