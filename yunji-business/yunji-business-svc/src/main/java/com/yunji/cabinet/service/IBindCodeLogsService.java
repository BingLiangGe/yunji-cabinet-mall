package com.yunji.cabinet.service;

import com.yunji.cabinet.domain.BindCodeLogsDO;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.service
 * @FileName IBindCodeLogsService.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-03-30 13:40:35
 * @Description 货柜接口
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * Huaaotian				2024-03-30 13:40:35		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
public interface IBindCodeLogsService {
    void create(BindCodeLogsDO logs);
}
