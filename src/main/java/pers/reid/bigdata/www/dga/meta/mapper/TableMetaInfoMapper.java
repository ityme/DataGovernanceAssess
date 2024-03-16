package pers.reid.bigdata.www.dga.meta.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import pers.reid.bigdata.www.dga.meta.bean.po.TableMetaInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 元数据表 Mapper 接口
 * </p>
 * @author reid
 * @since 2024-03-15
 */
@Mapper
@DS("dga")
public interface TableMetaInfoMapper extends BaseMapper<TableMetaInfo> {

    @Select("${sql}")
    List<TableMetaInfo> pageListQuery(String sql);

    @Select("${sql}")
    Long totalCountQuery(String sql);


    // "SELECT " +
    // "    tm.id tm_id, te.id te_id, tm.*, te.* " +
    // "FROM table_meta_info tm" +
    // "    JOIN table_meta_info_extra te" +
    // "        ON tm.schema_name = te.schema_name" +
    // "            AND tm.table_name = te.table_name" +
    // "WHERE tm.assess_date = #{assessDate}")
    @Select("SELECT " + "    tm.id tm_id, te.id te_id, tm.*, te.* " + "FROM table_meta_info tm" + "    JOIN " +
            "table_meta_info_extra te" + "        ON tm.schema_name = te.schema_name" + "            AND tm" +
            ".table_name = te.table_name" + "where tm.assess_date = #{assessDate}")
    @ResultMap("meta_result_map")
    List<TableMetaInfo> getJoinInfoList(@Param("assessDate") String assessDate);
}


