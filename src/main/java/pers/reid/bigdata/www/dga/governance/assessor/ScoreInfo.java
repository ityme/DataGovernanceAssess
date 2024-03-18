package pers.reid.bigdata.www.dga.governance.assessor;

import lombok.Setter;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ScoreInfo {
    // 记录临时的打分结果.
    private BigDecimal score;
    private String problem;
    private String comment;
}
