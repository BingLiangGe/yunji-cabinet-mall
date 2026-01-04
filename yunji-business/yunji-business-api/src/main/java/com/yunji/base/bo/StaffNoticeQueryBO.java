package com.yunji.base.bo;

import lombok.Builder;
import lombok.Data;

/**
 * @author : peter-zhu
 * @date : 2024/12/14 09:32
 * @description : TODO
 **/
@Data
@Builder
public class StaffNoticeQueryBO {
    private Long noticeId;
    private String userType;
    private Integer messageType;
}
