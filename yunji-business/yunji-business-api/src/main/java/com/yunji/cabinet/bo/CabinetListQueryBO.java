package com.yunji.cabinet.bo;

import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CabinetListQueryBO {

    private Long agentId;
    private Long siteId;

    private String containerName;
    private String agentName;
    private String siteName;
    private String chipType;
    private String version;
    private List<Long> agentIds;
    private List<Long> siteIds;
    private List<Long> typeIds;
    private List<Integer> onlineStatusList;
    private List<String> chipTypeList;
    private List<String> versionList;
    private List<Long> containerIds;
    private boolean whetherBind;
    /*是否绑定 0-是 1-否*/
    private Integer versionBind;

    @TableLogic
    private Integer delFlag;

    public CabinetListQueryBO(List<Long> containerIds,boolean whetherBind) {
        this.containerIds = containerIds;
        this.whetherBind = whetherBind;
    }

    public void setWhetherBind(boolean whetherBind) {
        this.whetherBind = true;
    }
}
