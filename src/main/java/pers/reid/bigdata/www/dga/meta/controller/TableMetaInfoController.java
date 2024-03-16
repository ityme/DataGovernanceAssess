package pers.reid.bigdata.www.dga.meta.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;
import pers.reid.bigdata.www.dga.meta.bean.qo.TableMetaInfoQo;
import pers.reid.bigdata.www.dga.meta.bean.vo.TableMetaInfoVo;
import pers.reid.bigdata.www.dga.meta.bean.vo.VoWrapper;
import pers.reid.bigdata.www.dga.meta.service.TableMetaInfoService;

import java.util.List;

/**
 * <p>
 * 元数据表 前端控制器
 * </p>
 *
 * @author reid
 * @since 2024-03-15
 */
@RestController
@RequestMapping("/meta/tableMetaInfo")
public class TableMetaInfoController {

    @Autowired
    TableMetaInfoService tableMetaInfoService;


    @GetMapping("")
    public String tableList (TableMetaInfoQo tmq) {
        List<TableMetaInfo> list = tableMetaInfoService.getTableMetaInfoList(tmq);
        Long totalCount = tableMetaInfoService.getTotalCount(tmq);

        return VoWrapper.listJSONify(totalCount, list);
    }
}
