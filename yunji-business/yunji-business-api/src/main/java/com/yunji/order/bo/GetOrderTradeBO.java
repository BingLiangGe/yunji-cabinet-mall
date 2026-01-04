package com.yunji.order.bo;

import lombok.Data;

/**
 * @author : peter-zhu
 * @date : 2024/12/17 14:27
 * @description : TODO
 **/
@Data
public class GetOrderTradeBO {
    private Long orderId;
    private Integer tradeType;

    public GetOrderTradeBO(Long orderId, Integer tradeType) {
        this.orderId = orderId;
        this.tradeType = tradeType;
    }
}
