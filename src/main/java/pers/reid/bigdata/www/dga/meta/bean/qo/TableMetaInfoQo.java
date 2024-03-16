package pers.reid.bigdata.www.dga.meta.bean.qo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TableMetaInfoQo extends BaseQo {
    private String schemaName;
    private String tableName;
    private String dwLevel;
}
