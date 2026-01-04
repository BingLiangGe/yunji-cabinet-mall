package com.yunji.order.bo;

import lombok.Data;

import java.util.Date;

/**
 * @author : peter-zhu
 * @date : 2024/12/17 19:48
 * @description : TODO
 **/
@Data
public class ListScaleOrderBO {
    private Date time;
    private Integer orderStatus;
    private Integer settlement;

    public ListScaleOrderBO(Integer orderStatus, Integer settlement, Date time) {
        this.orderStatus = orderStatus;
        this.settlement = settlement;
        this.time = time;
    }
}
