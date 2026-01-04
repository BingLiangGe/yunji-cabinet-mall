package com.yunji.cabinet.bo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CabinetCellUpdateBO {

    private Long productId;
    private Integer unlock;
    private Integer status;
    private Integer sendStatus;

    private Long cellId;
    private Integer ordinal;
    private Long containerId;

}
