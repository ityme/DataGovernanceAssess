package pers.reid.bigdata.www.dga.meta.controller;

import com.alibaba.fastjson.JSON;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfoExtra;
import pers.reid.bigdata.www.dga.meta.bean.qo.TableMetaInfoQo;
import pers.reid.bigdata.www.dga.meta.bean.vo.VoWrapper;
import pers.reid.bigdata.www.dga.meta.service.TableMetaInfoExtraService;
import pers.reid.bigdata.www.dga.meta.service.TableMetaInfoService;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 元数据表 前端控制器
 * </p>
 * @author reid
 * @since 2024-03-15
 */
// @CrossOrigin(origins = "*")
@RestController
@RequestMapping("/tableMetaInfo")
public class TableMetaInfoController {
    @Autowired
    TableMetaInfoService tableMetaInfoService;
    @Autowired
    TableMetaInfoExtraService tableMetaInfoExtraService;
















    @GetMapping("/table-list")
    public String tableList(TableMetaInfoQo tmq) {
        List<TableMetaInfo> list = tableMetaInfoService.getTableMetaInfoList(tmq);
        Long totalCount = tableMetaInfoService.getTotalCount(tmq);

        return VoWrapper.listJSONify(totalCount, list);
    }

    @PostMapping("/tableExtra")
    public String tableExtra(@RequestBody TableMetaInfoExtra tableMetaInfoExtra) {
        // 修改时间
        tableMetaInfoExtra.setUpdateTime(new Date());
        tableMetaInfoExtraService.updateById(tableMetaInfoExtra);
        return "success";
    }


    @PostMapping("/init-tables/{schemaName}/{assessDate}")
    public String initTables(@PathVariable("schemaName") String schemaName,
                             @PathVariable("assessDate") String assessDate) {
        try {
            tableMetaInfoService.init(schemaName, assessDate);
        } catch (Exception e) {
            System.out.println("手动更新全表元数据失败.....");
        }

        return "success";

    }


    @GetMapping("/table/{id}")
    public String tableOne(@PathVariable("id") Long id) {
        TableMetaInfo info = tableMetaInfoService.getById(id);
        TableMetaInfoExtra extra = tableMetaInfoExtraService.lambdaQuery().eq(TableMetaInfoExtra::getSchemaName,
                info.getSchemaName()).eq(TableMetaInfoExtra::getTableName, info.getTableName()).one();
        info.setTableMetaInfoExtra(extra);
        return JSON.toJSONString(info);
    }
}
