package com.yunji.order.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yunji.common.base.PageDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * @author ; peter-zhu
 * @date ; 2024/12/18 20;07
 * @description ; TODO
 **/
@EqualsAndHashCode(callSuper = true)
@Data
public class RefundPageDTO extends PageDTO {
    private Integer applyStatus;
    private String orderCode;
    private String productName;
    private String memberName;
    private String memberPhone;
    private String containerName;
    private String agentName;
    private String siteName;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate beginApplyTime;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endedApplyTime;
}
