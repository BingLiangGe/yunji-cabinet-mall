package com.yunji.common.constant;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.netty.constant
 * @FileName CabinetCode.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-07-29 14:46:08
 * @Description 智能柜常量
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-07-29 14:46:08		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
public final class CabinetCode {
    public static final String CABINET_ALIVE = "cabinet:alive:";
    // 货柜检查
    public static final String CABINET_CHECKED = "cabinet:checked:";
    // 货柜版本
    public static final String CABINET_VERSION = "cabinet:version:";
    // 货柜升级
    public static final String CABINET_UPGRADE = "cabinet:upgrade:";
    // 货柜升级任务
    public static final String CABINET_UPGRADE_TASK = "cabinet:upgrade:task:";
    // 货柜操作
    public static final String CABINET_OPERATE = "cabinet:operate:";

    private CabinetCode() {
    }
}