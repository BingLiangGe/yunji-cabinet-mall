package com.yunji.common.base;

import lombok.Data;

import java.util.Date;
import java.util.Map;

/**
 * @author : peter-zhu
 * @date : 2024/12/25 10:18
 * @description : TODO
 **/
@Data
public class RuoYiBaseEntity extends PageDTO implements java.io.Serializable, ParamsHandleDTO {
    public Map<String, Object> getParams() {
        return ParamsHandleDTO.super.get();
    }

    private String createBy;

    private Date createTime;

    private String updateBy;

    private Date updateTime;

    private String remark;
}
