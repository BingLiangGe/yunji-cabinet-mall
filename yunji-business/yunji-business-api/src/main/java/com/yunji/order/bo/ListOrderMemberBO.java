package com.yunji.order.bo;

import com.yunji.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author : peter-zhu
 * @date : 2024/12/18 13:55
 * @description : TODO
 **/
@Data
public class ListOrderMemberBO {
    private Long memberId;
    private Integer readStatus;

    @ApiModelProperty("订单状态数组")
    private List<Integer> orderStatusList;

    @ApiModelProperty("字符型订单状态")
    private String orderStatusArray;

    public List<Integer> getOrderStatusList() {
        if (BeanUtils.isNotNull(getOrderStatusArray()) && !getOrderStatusArray().isEmpty()) {
            String[] array = getOrderStatusArray().split("_");
            return Arrays.stream(array)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        }
        return orderStatusList;
    }

    public ListOrderMemberBO(Long memberId, Integer readStatus) {
        this.memberId = memberId;
        this.readStatus = readStatus;
    }
}
