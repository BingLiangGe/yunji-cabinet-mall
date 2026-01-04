package com.yunji.cabinet.bo;

import com.yunji.cabinet.domain.CabinetCell;
import com.yunji.product.bo.ProductBelongBO;
import lombok.Data;

@Data
public class CabinetCellBO {

    private CabinetCell cell;
    private ProductBelongBO productBelongBO;

}
