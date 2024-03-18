package pers.reid.bigdata.www.dga.governance.assessor.storage;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Component;
import pers.reid.bigdata.www.dga.constant.Const;
import pers.reid.bigdata.www.dga.governance.assessor.Assessor;
import pers.reid.bigdata.www.dga.governance.assessor.ScoreInfo;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceMetric;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;

import java.math.BigDecimal;
import java.util.List;

@Component("TABLE_LIFECYCLE")
public class TableLifecycleAssessor extends Assessor {
    // NOTE 生命周期: 即数据表的保存天数, 超出日期自动清理
    //  有: 未设定 | 永不清理 | n天后清理 三种状态
    @Override
    public ScoreInfo run(String assessDate, TableMetaInfo table, GovernanceMetric metric) {
        // 取出当前表的生命周期类型 与 生命周期天数 ， 与指标中定义的参数进行比对判断。
        JSONObject paramJson = JSON.parseObject(metric.getMetricParamsJson());
        Integer days = paramJson.getInteger("days");
        // 表的生命周期类型
        String lcType = table.getTableMetaInfoExtra().getLifecycleType();
        // 表的生命周期天数
        Long lcDays = table.getTableMetaInfoExtra().getLifecycleDays();
        ScoreInfo scoreInfo = new ScoreInfo(BigDecimal.TEN, null, null);

        // 未设定生命周期类型
        if (null == lcType || Const.LIFECYCLE_TYPE_UNSET.equals(lcType)) {
            scoreInfo.setScore(BigDecimal.ZERO);
            scoreInfo.setProblem("未设定生命周期类型");
            return scoreInfo;
        }

        // 日分区
        if (Const.LIFECYCLE_TYPE_DAY.equals(lcType)) {
            List<JSONObject> partitionJsonArr = JSON.parseArray(table.getPartitionColNameJson(), JSONObject.class);
            if (partitionJsonArr == null || partitionJsonArr.isEmpty()) {
                scoreInfo.setScore(BigDecimal.ZERO);
                scoreInfo.setProblem("日分区表未设定分区信息");
                return scoreInfo;
            }

            // 生命周期天数检测
            if (null == lcDays || lcDays == -1L) {
                scoreInfo.setScore(BigDecimal.ZERO);
                scoreInfo.setProblem("日分区表未设定生命周期天数");
                return scoreInfo;
            }

            // 设定的生命周期天数  与  指标参数中的天数进行比较
            if (lcDays > days) {
                scoreInfo.setScore(BigDecimal.valueOf(days * 10 / lcDays));
                scoreInfo.setProblem("生命周期天数超过建议值");
                return scoreInfo;
            }
        }
        return scoreInfo;

    }
}