package com.yunji.order.convert;

import com.google.common.collect.Lists;
import com.yunji.common.constant.Constants;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.order.bo.OrderScaleBO;
import com.yunji.order.domain.OrderDO;
import com.yunji.order.dto.OrderVisualDTO;
import com.yunji.order.dto.OrderVisualDetailDTO;
import com.yunji.system.context.SystemContext;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2024/11/30 13:41
 * @description : TODO
 **/
public class OrderConvert {

    /**
     * @param : phone
     * @return : java.lang.String
     * @author : peter-zhu
     * @date : 2024/12/18 14:59
     * @description : 订单的用户手机号脱敏
     */
    public static String encryptMemberPhone(String phone) {
        if (BeanUtils.isNotNull(phone) && phone.length() == 11) {
            return phone.replaceAll("(\\d{3})\\d{4}(\\d{4})", "$1****$2");
        }
        return phone;
    }

    /**
     * @param : list
     * @return : java.util.List<com.yunji.order.domain.Order>
     * @author : peter-zhu
     * @date : 2024/12/18 15:00
     * @description : 订单的用户手机号脱敏 支持数组 并帮判断非管理员才脱敏
     */
    public static List<OrderDO> convertByNotAdmin(List<OrderDO> list) {
        if (!SystemContext.isPlate()) {
            for (OrderDO order : list) {
                order.setMemberPhone(encryptMemberPhone(order.getMemberPhone()));
            }
        }
        return list;
    }

    public static OrderScaleBO buildOrderScaleBO(OrderDO order) {
        return new OrderScaleBO(order.getOrderId(), order.getOrderStatus(), order.getManagerId(),
                order.getAgentId(), order.getSettlement());

    }

    public static OrderVisualDTO convertQueueDTO(OrderDO order) {
        OrderVisualDTO orderVisualDTO = new OrderVisualDTO();
        BeanUtils.clone(order, orderVisualDTO);
        orderVisualDTO.setSystemCode(Constants.SYSTEM_NAME);
        orderVisualDTO.setContainerType(Constants.SYSTEM_NAME);
        orderVisualDTO.setContainerTypeName("智能柜");
        OrderVisualDetailDTO detail = new OrderVisualDetailDTO();
        BeanUtils.clone(order, detail);
        BigDecimal actualAmount = order.getActualAmount();
        detail.setPayableAmount(actualAmount);
        detail.setPayableUnitAmount(actualAmount);
        detail.setProductNums(1);
        orderVisualDTO.setDetailList(Lists.newArrayList(detail));
        return orderVisualDTO;
    }
}
