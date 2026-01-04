package com.yunji.cabinet.service.impl;

import com.yunji.cabinet.dao.IBindCodeLogsDao;
import com.yunji.cabinet.domain.BindCodeLogsDO;
import com.yunji.cabinet.service.IBindCodeLogsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.service.impl
 * @FileName BindCodeLogsServiceImpl.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-03-30 10:02:33
 * @Description 货柜类型接口
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * Huaaotian				2024-03-30 10:02:33		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
@Service
public class BindCodeLogsServiceImpl implements IBindCodeLogsService {
    @Resource
    IBindCodeLogsDao bindCodeLogsDao;

    @Override
    public void create(BindCodeLogsDO logs) {
        bindCodeLogsDao.save(logs);
    }
}
