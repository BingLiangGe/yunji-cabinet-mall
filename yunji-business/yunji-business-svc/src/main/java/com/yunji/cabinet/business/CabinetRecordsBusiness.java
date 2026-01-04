package com.yunji.cabinet.business;

import com.yunji.cabinet.domain.CabinetRecordsDO;
import com.yunji.cabinet.params.CabinetRecordsParam;
import com.yunji.cabinet.service.ICabinetRecordsService;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.enums.common.RoleTypes;
import com.yunji.common.model.dto.LoginInfo;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.system.service.TokenService;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.business
 * @FileName CabinetRecordsBusiness.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-06-06 16:04:41
 * @Description 货柜操作日志业务处理
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-06-06 16:04:41		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
@Component
public class CabinetRecordsBusiness extends BaseBusiness {
    @Resource
    ICabinetRecordsService recordsService;

    @Resource
    TokenService tokenService;

    /**
     * @return List<CabinetRecords> 操作日志记录列表
     * @Title search
     * @Intro 查询操作日志记录列表
     * @Date 2024-06-09 22:19:55.952
     */
    public List<CabinetRecordsDO> search(CabinetRecordsParam param) {
        return recordsService.search(param);
    }

    /**
     * -------------------------------------搜索栏--------------------------------
     */
    public void handleParam(CabinetRecordsParam param) {
        LoginInfo user = tokenService.getUser();
        Long belongId = user.getBelongId();
        String userType = user.getUserType();
        String roleType = RoleTypes.get(userType);
        logs.info("【日志搜索栏】用户所属ID:{},用户类型={}:{}", belongId, userType, roleType);

        if (RoleTypes.AGENT.getCode().equals(userType)) {
            param.setParentId(belongId);
        }
        if (RoleTypes.SITE.getCode().equals(userType)) {
            param.setBelongId(belongId);
        }
    }

    public List<String> searchContainerName(String containerName) {
        Assert.isTrue((containerName.length() <= 15), "输入的货柜名称不合规");

        CabinetRecordsParam param = new CabinetRecordsParam();
        param.setContainerName(containerName);
        param.setSearchFiled("cl.container_name");
        handleParam(param);
        List<String> list = recordsService.searchTableField(param);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }

    public List<String> searchUserName(String userName) {
        Assert.isTrue((userName.length() <= 15), "输入的用户名称不合规");
        CabinetRecordsParam param = new CabinetRecordsParam();
        param.setUserName(userName);
        param.setSearchFiled("cl.user_name");
        handleParam(param);
        List<String> list = recordsService.searchTableField(param);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }

    public List<String> searchSiteName(String siteName) {
        Assert.isTrue((siteName.length() <= 15), "输入的网点名称不合规");
        CabinetRecordsParam param = new CabinetRecordsParam();
        param.setSiteName(siteName);
        param.setSearchFiled("cl.site_name");
        handleParam(param);
        List<String> list = recordsService.searchTableField(param);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }
}