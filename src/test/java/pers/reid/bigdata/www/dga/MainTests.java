package pers.reid.bigdata.www.dga;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import pers.reid.bigdata.www.dga.governance.service.GovernanceAssessDetailService;
import pers.reid.bigdata.www.dga.meta.service.TableMetaInfoService;

@SpringBootTest
class MainTests {
    @Autowired
    private TableMetaInfoService tableMetaInfoService;
    @Autowired
    private GovernanceAssessDetailService governanceAssessDetailService;


    @Test
    void contextLoads() {
    }

    @Test
    void test() {
        // tableMetaInfoService.init("gmall", "2022-06-08");
        governanceAssessDetailService.mainAssess("2022-06-08");
    }
}
