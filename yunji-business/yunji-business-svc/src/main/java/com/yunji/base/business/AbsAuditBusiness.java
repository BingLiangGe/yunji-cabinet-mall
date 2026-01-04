package com.yunji.base.business;

import com.yunji.base.bo.BelongSelectQueryBO;
import com.yunji.base.bo.ManagerUpdateBO;
import com.yunji.base.consumer.BaseDataConsumer;
import com.yunji.base.context.BaseCache;
import com.yunji.base.domain.*;
import com.yunji.base.dto.AgentDTO;
import com.yunji.base.dto.SiteDTO;
import com.yunji.base.engine.generate.BaseDataCodeGenerate;
import com.yunji.base.enums.AgentMode;
import com.yunji.base.enums.AuditStatus;
import com.yunji.base.enums.ScaleTypes;
import com.yunji.base.enums.SwitchStatus;
import com.yunji.base.service.*;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.constant.LogicCode;
import com.yunji.common.enums.business.AuditTypes;
import com.yunji.common.enums.common.ErrorEnum;
import com.yunji.common.enums.common.RoleTypes;
import com.yunji.common.model.domain.SiteDO;
import com.yunji.common.model.domain.SysUserDO;
import com.yunji.common.model.dto.LoginInfo;
import com.yunji.common.utils.DecimalUtils;
import com.yunji.common.utils.SecurityUtils;
import com.yunji.common.utils.TimeUtils;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.product.bo.ProductAgentListQueryBO;
import com.yunji.product.cache.ProductCache;
import com.yunji.product.domain.ProductAgentDO;
import com.yunji.product.domain.ProductDO;
import com.yunji.system.context.SystemContext;
import com.yunji.system.service.ISysRoleService;
import com.yunji.system.service.ISysUserService;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

import static com.yunji.common.constant.OSCode.*;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.user.business
 * @FileName AbsAuditBusiness.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-09-12 19:40:11
 * @Description 抽象审核业务处理类
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-09-12 19:40:11		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
public abstract class AbsAuditBusiness extends BaseBusiness {



}