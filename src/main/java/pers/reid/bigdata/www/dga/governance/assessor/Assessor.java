package pers.reid.bigdata.www.dga.governance.assessor;

import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceAssessDetail;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceMetric;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.util.Date;

public abstract class Assessor {


    public final GovernanceAssessDetail doAssess(String assessDate, TableMetaInfo table, GovernanceMetric metric,
                                                 GovernanceAssessDetail note) {
        System.out.printf("start :---:  考评日期: %s 考评表: %s 考评指标表: %s 记录表: %s \n", assessDate, table.getTableName(),
                metric.getMetricName(), note.getClass().getSimpleName());

        // 定义考评的整个流程
        // 1. 给governanceAssessDetail对象中的字段赋值
        note.setCreateTime(new Date());
        note.setAssessDate(assessDate);
        note.setSchemaName(table.getSchemaName());
        note.setTableName(table.getTableName());
        note.setMetricId(metric.getId().toString());
        note.setMetricName(metric.getMetricName());
        note.setGovernanceType(metric.getGovernanceType());
        note.setTecOwner(table.getTableMetaInfoExtra().getTecOwnerUserName());
        // 分数，默认给满分(10分) ,在 checkProblem过程中，按照实际情况，重新给分
        note.setAssessScore(BigDecimal.TEN);
        // 异常信息处理
        try {
            ScoreInfo scoreInfo = run(assessDate, table, metric);
            note.setAssessScore(scoreInfo.getScore());
            note.setAssessProblem(scoreInfo.getProblem());
            note.setAssessComment(scoreInfo.getComment());
        } catch (Exception e) {

            System.out.println("============================");
            e.printStackTrace();
            System.out.println("============================");

            // 考评过程中出现异常
            note.setIsAssessException("1");
            // 异常信息 获取完整的堆栈信息. 通用代码,没必要研究什么意思.
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            e.printStackTrace(printWriter);
            note.setAssessExceptionMsg(stringWriter.toString().substring(Math.min(2000,
                    stringWriter.toString().length())));
        }
        // 根据分数，判断是否要给定治理链接
        String governanceUrl = metric.getGovernanceUrl();
        if(note.getAssessScore().longValue() < 10L && governanceUrl !=null ){
            //   /table_meta/table_meta/detail?tableId={tableId}
            governanceUrl = governanceUrl.replace("{tableId}" , table.getId().toString()) ;
            note.setGovernanceUrl( governanceUrl) ;
        }

        return note;
    }

    public abstract ScoreInfo run(String assessDate, TableMetaInfo table, GovernanceMetric metric);

}
