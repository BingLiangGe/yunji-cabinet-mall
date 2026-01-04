package com.yunji.cabinet.business;

import com.yunji.base.context.BaseCache;
import com.yunji.base.domain.BelongDO;
import com.yunji.cabinet.bo.CabinetTemplateBO;
import com.yunji.cabinet.domain.CabinetShapeDO;
import com.yunji.cabinet.domain.CabinetTemplateDO;
import com.yunji.cabinet.domain.CabinetTemplateCellDO;
import com.yunji.cabinet.dto.CabinetFiledDTO;
import com.yunji.cabinet.dto.TemplateDTO;
import com.yunji.cabinet.service.ICabinetShapeService;
import com.yunji.cabinet.service.ICabinetTemplateCellService;
import com.yunji.cabinet.service.ICabinetTemplateService;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.enums.common.RoleTypes;
import com.yunji.common.model.dto.LoginInfo;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.system.service.TokenService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
 * @Package com.yunji.web.business
 * FileName:	CabinetTemplateBusiness.java
 * Copyright:	Copyright © 2024 云集互联 All Rights Reserved
 * Company:		云集互联
 * @version: 1.0
 * @since: JDK 1.8.0_202
 * Create at:   2024-04-07 16:57:15
 * Description:
 * 货柜模板业务处理
 * Modification History:
 * Author					Date						Version			Description
 * --------------------------------------------------------------------------------
 * XiaoZhang				2024-04-07 16:57:15			1.0				1.0 Version
 */
@Component
public class CabinetTemplateBusiness extends BaseBusiness {
    @Resource
    ICabinetShapeService shapeService;

    @Resource
    ICabinetTemplateService templateService;

    @Resource
    ICabinetTemplateCellService templateCellService;

    @Resource
    TokenService tokenService;

    /**
     * @param params 参数信息
     * @Title handleParam
     * @Desc 处理用户参数信息
     * @Date 2024-09-09 16:19:42.109
     */
    private void handleParam(CabinetFiledDTO params) {
        LoginInfo user = tokenService.getUser();
        Long belongId = user.getBelongId();
        String userType = user.getUserType();
        String userText = RoleTypes.get(userType);
        logs.info("【货柜模板】当前用户所属ID:{}, 用户类型={}:{}", belongId, userType, userText);

        if (BeanUtils.equals(userType, RoleTypes.AGENT.getCode())) {
            params.setParentId(belongId);
        }
        if (BeanUtils.equals(userType, RoleTypes.SITE.getCode(), RoleTypes.STAFF.getCode())) {
            params.setBelongId(belongId);
        }
    }

    public CabinetTemplateBO selectTemplateById(Long id) {
        return templateService.select(id);
    }


    /**
     * @Title checkContainerShape
     * @Desc 校验货柜形状信息
     * @Date 2024-04-09 14:51:38
     * @Param template 货柜模版
     */
    private void checkContainerShape(CabinetTemplateDO template) {
        Long shapeId = template.getShapeId();
        logs.info("【货柜模板】货柜外形ID:{}", shapeId);
        CabinetShapeDO shape = shapeService.select(shapeId);
        Assert.isTrue(BeanUtils.isNotNull(shape), "未找到货柜形状信息");
        template.setShapeName(shape.getShapeName());

        List<CabinetTemplateCellDO> cells = template.getList();
        Assert.isTrue(BeanUtils.isNotNull(cells), "请添加模板商品信息");
        int count = cells.size();
        Assert.isTrue((shape.getNums() == count), "模板货柜商品请补充完整");
        template.setNums(shape.getNums());
    }

    @Transactional
    public Long create(CabinetTemplateDO template) {
        checkContainerShape(template);
        List<CabinetTemplateCellDO> cells = template.getList();

        LoginInfo user = tokenService.getUser();
        Long belongId = user.getBelongId();

        String userType = user.getUserType();
        String userText = RoleTypes.get(userType);
        logs.info("【货柜模板】当前用户所属ID:{},用户类型={}:{}", belongId, userType, userText);

        BelongDO belong = BaseCache.getBelong(belongId);
        Assert.isTrue(BeanUtils.isNotNull(belong), "未找到用户所属单位信息");
        Long siteId = belong.getSiteId();
        Long agentId = belong.getAgentId();
        template.setAgentId(agentId);
        template.setManagerId(siteId);
        template.setBelongId(belongId);
        template.setUserType(userType);

        Assert.isTrue(templateService.create(template), "添加失败");
        for (CabinetTemplateCellDO cell : cells) {
            cell.setTemplateId(template.getTemplateId());
            CabinetTemplateCellDO create = new CabinetTemplateCellDO();
            BeanUtils.clone(cell, create);
            Assert.isTrue(templateCellService.create(create), "添加失败");
        }
        return template.getTemplateId();
    }

    @Transactional
    public boolean update(TemplateDTO template) {
        Long templateId = template.getTemplateId();
        logs.info("【货柜模板】货柜模板ID:{}", templateId);
        Assert.isTrue(BeanUtils.isNotNull(templateId), "未找到模板信息");

        CabinetTemplateDO createTemplate = new CabinetTemplateDO();
        BeanUtils.clone(template, createTemplate);
        checkContainerShape(createTemplate);
        List<CabinetTemplateCellDO> cells = template.getList();

        Assert.isTrue(templateService.update(createTemplate), "更新失败");
        Assert.isTrue(templateCellService.deleteByTemplateIds(template.getTemplateId()), "更新失败");
        for (CabinetTemplateCellDO cell : cells) {
            cell.setTemplateId(templateId);
            CabinetTemplateCellDO create = new CabinetTemplateCellDO();
            BeanUtils.clone(cell, create);
            templateCellService.create(create);
        }
        return true;
    }

    /**
     * @param ids 模板ID数组
     * @Title delete
     * @Desc 删除模板信息
     * @Date 2024-08-26 14:50:42.310
     */
    @Transactional
    public void delete(Long... ids) {
        Assert.isTrue(templateCellService.deleteByTemplateIds(ids), "删除失败");
        Assert.isTrue(templateService.delete(ids), "删除失败");
    }

    /**---------------------------------------------搜索栏-----------------------------------------------*/

    /**
     * @param createName 创建人名称
     * @Title searchCreateName
     * @Desc 创建人搜索
     * @Date 2024-08-24 16:15:10.081
     * @Return List<String> 匹配名称
     */
    public List<String> searchCreateName(String createName) {
        Assert.isTrue((createName.length() <= 15), "输入的账号名称不合规");

        CabinetFiledDTO params = new CabinetFiledDTO();
        params.setSearchFiled("t.create_name");
        params.setCreateName(createName);
        handleParam(params);
        List<String> list = templateService.searchTableField(params);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }
}
