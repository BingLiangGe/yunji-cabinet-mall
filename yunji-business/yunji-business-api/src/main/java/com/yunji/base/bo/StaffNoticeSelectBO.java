package com.yunji.base.bo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StaffNoticeSelectBO {
    private Long noticeId;
    private String userType;
    private Integer messageType;
}
