package pers.reid.bigdata.www.dga.governance.assessor.spec;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Component;
import pers.reid.bigdata.www.dga.governance.assessor.Assessor;
import pers.reid.bigdata.www.dga.governance.assessor.ScoreInfo;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceMetric;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component("TABLE_COLUMN_COMMENT")
public class TableColumnCommentAssessor extends Assessor {
    // 查看表字段 备注是否齐全

    @Override
    public ScoreInfo run(String assessDate, TableMetaInfo table, GovernanceMetric metric) {
        List<JSONObject> colJsonList = JSON.parseArray(table.getColNameJson(), JSONObject.class);
        ArrayList<String> missCommentColName = new ArrayList<>();
        for (JSONObject i : colJsonList) {
            String comment = i.getString("comment");
            if (null == comment || comment.trim().isEmpty()) {
                missCommentColName.add(i.getString("name"));
            }
        }
        ScoreInfo scoreInfo = new ScoreInfo(BigDecimal.TEN, null, null);
        if (!missCommentColName.isEmpty()) {
            scoreInfo.setProblem("有字段没有设置备注");
            scoreInfo.setComment("没有备注的字段: " + missCommentColName);
            scoreInfo.setScore(BigDecimal.valueOf(10L - missCommentColName.size() / colJsonList.size() * 10L));
        }
        return scoreInfo;
    }
}
