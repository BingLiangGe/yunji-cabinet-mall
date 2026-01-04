package com.yunji.order.bo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author : peter-zhu
 * @date : 2024/11/30 11:37
 * @description : TODO
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderScaleBO {
    private Long orderId;
    private Integer orderStatus;
    private Long managerId;
    private Long agentId;
    private Integer settlement;
}
