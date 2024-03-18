package pers.reid.bigdata.www.dga.governance.assessor.calc;

import com.alibaba.fastjson.JSON;
import org.springframework.stereotype.Component;
import pers.reid.bigdata.www.dga.governance.assessor.Assessor;
import pers.reid.bigdata.www.dga.governance.assessor.ScoreInfo;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceMetric;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

@Component("TABLE_NO_PRODUCE")
public class TableNoProduceAssessor extends Assessor {

    @Override
    public ScoreInfo run(String assessDate, TableMetaInfo table, GovernanceMetric metric) {
        // 表的最后访问时间  与  当前考评日期 的差值， 是否超过指标参数中定义的days
        Integer days = JSON.parseObject(metric.getMetricParamsJson()).getInteger("days");
        ScoreInfo scoreInfo = new ScoreInfo(BigDecimal.TEN, null, null);
        try {
            Date today = new SimpleDateFormat("yyyy-MM-dd").parse(assessDate);
            long diff = (today.getTime() - table.getTableLastModifyTime().getTime()) / (1000 * 60 * 60 * 24);
            if (diff > days.longValue()) {
                scoreInfo.setScore(BigDecimal.ZERO);
                scoreInfo.setProblem(String.format("超过 %s天 无产出", days));
                scoreInfo.setComment(String.format("实际超过 %s天 无产出", diff));
            }
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        return scoreInfo;
    }
}
