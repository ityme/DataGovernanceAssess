package pers.reid.bigdata.www.dga.governance.assessor.storage;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.sun.org.apache.bcel.internal.generic.NEW;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import pers.reid.bigdata.www.dga.governance.assessor.Assessor;
import pers.reid.bigdata.www.dga.governance.assessor.ScoreInfo;
import pers.reid.bigdata.www.dga.governance.bean.po.GovernanceMetric;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;
import pers.reid.bigdata.www.dga.meta.service.TableMetaInfoService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Component("TABLE_SIMILAR")
public class TableSimilarAssessor extends Assessor {
    @Autowired
    TableMetaInfoService tableMetaInfoService;

    public static float getSimilarityRatio(String str, String target) {
        // https://www.cnblogs.com/shangyangyang/p/11350322.html
        int[][] d; // 矩阵
        int n = str.length();
        int m = target.length();
        int i; // 遍历str的
        int j; // 遍历target的
        char ch1; // str的
        char ch2; // target的
        int temp; // 记录相同字符,在某个矩阵位置值的增量,不是0就是1
        if (n == 0 || m == 0) {
            return 0;
        }
        d = new int[n + 1][m + 1];
        for (i = 0; i <= n; i++) { // 初始化第一列
            d[i][0] = i;
        }

        for (j = 0; j <= m; j++) { // 初始化第一行
            d[0][j] = j;
        }

        for (i = 1; i <= n; i++) { // 遍历str
            ch1 = str.charAt(i - 1);
            // 去匹配target
            for (j = 1; j <= m; j++) {
                ch2 = target.charAt(j - 1);
                if (ch1 == ch2 || ch1 == ch2 + 32 || ch1 + 32 == ch2) {
                    temp = 0;
                } else {
                    temp = 1;
                }
                // 左边+1,上边+1, 左上角+temp取最小
                d[i][j] = Math.min(Math.min(d[i - 1][j] + 1, d[i][j - 1] + 1), d[i - 1][j - 1] + temp);
            }
        }
        return (1 - (float) d[n][m] / Math.max(str.length(), target.length())) * 100F;
    }

    @Override
    public ScoreInfo run(String assessDate, TableMetaInfo table, GovernanceMetric metric) {
        // 当前被考评表的字段 与 同层次其他表的字段进行比对， 判断重复字段是否超过指标参数的建议值
        JSONObject paramJson = JSON.parseObject(metric.getMetricParamsJson());
        float percent = (float) paramJson.getInteger("percent"); // 70    70%

        String name = table.getTableName();
        String level = table.getTableMetaInfoExtra().getDwLevel();

        List<HashMap<String, Float>> tables = new ArrayList<>();
        for (TableMetaInfo i : tableMetaInfoService.lambdaQuery().likeLeft(TableMetaInfo::getTableName,
                level.toLowerCase() + "_%").list()) {
            // 可以通过降低percent的方式,做测试.
            float similarityRatio = getSimilarityRatio(i.getTableName(), name);
            if (similarityRatio == 100F || similarityRatio < percent) {
                // 完全重名, 即自身 跳过     小于建议值 亦跳过
                continue;
            }
            HashMap<String, Float> map = new HashMap<>();
            map.put(i.getTableName(), similarityRatio);
            tables.add(map);

        }
        ScoreInfo scoreInfo = new ScoreInfo(BigDecimal.TEN, null, null);
        if (!tables.isEmpty()) {
            scoreInfo.setScore(BigDecimal.ZERO);
            scoreInfo.setProblem("存在相似表");
            scoreInfo.setComment("相似表: " + tables);
        }
        return scoreInfo;
    }
}
