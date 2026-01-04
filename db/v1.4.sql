
DROP TABLE t_site_audit;
DROP TABLE t_site_detail;
DROP TABLE t_audit_detail;


CREATE TABLE `t_site_audit` (
                                `audit_id` bigint NOT NULL AUTO_INCREMENT,
                                `audit_code` varchar(255)  NOT NULL COMMENT '审核编码',
                                `audit_status` int DEFAULT '0' COMMENT '审核状态 0-待审核 1-通过 2-驳回 3-已取消',
                                `audit_type` int DEFAULT '0' COMMENT '审核类型 0-账号审核 1-分润审核',
                                `agent_id` bigint NOT NULL COMMENT '代理ID',
                                `agent_name` varchar(32)  NOT NULL COMMENT '代理名称',
                                `site_id` bigint DEFAULT NULL COMMENT '网点ID',
                                `site_type` int NOT NULL COMMENT '网点类型',
                                `site_name` varchar(255)  NOT NULL COMMENT '网点名称',
                                `site_contacts` varchar(255)  NOT NULL COMMENT '网点联系人',
                                `site_tel` varchar(255)  NOT NULL COMMENT '网点联系人手机号',
                                `province_name` varchar(50)  NOT NULL COMMENT '省份名称',
                                `province_code` varchar(255)  NOT NULL COMMENT '省份代码',
                                `city_name` varchar(50)  NOT NULL COMMENT '城市名称',
                                `city_code` varchar(255)  NOT NULL COMMENT '城市代码',
                                `county_name` varchar(50)  NOT NULL COMMENT '区县名称',
                                `county_code` varchar(255)  NOT NULL COMMENT '区县代码',
                                `region` varchar(255)  DEFAULT NULL COMMENT '网点地址',
                                `address` varchar(255)  DEFAULT NULL COMMENT '网点详细地址',
                                `custom_price` int DEFAULT '0' COMMENT '自定义价格(0:关闭;1:开启;默认:0关闭)',
                                `scale_type` int DEFAULT '0' COMMENT '分成类型 0-不分成 1-按交易金额 2-按交易笔数',
                                `scale` decimal(10,4) DEFAULT '0.0000' COMMENT '分成比例/每笔金额',
                                `site_scale_dates` datetime DEFAULT NULL COMMENT '网点分成合同开始日期',
                                `site_scale_datee` datetime DEFAULT NULL COMMENT '网点分成合同结束日期',
                                `belong_id` bigint NOT NULL COMMENT '申请人所属ID',
                                `belong_name` varchar(32)  NOT NULL COMMENT '申请人所属名称',
                                `apply_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '申请时间',
                                `audit_belong_id` bigint DEFAULT NULL COMMENT '审核人所属ID',
                                `audit_belong_name` varchar(32)  DEFAULT NULL COMMENT '审核人所属名称',
                                `audit_time` datetime DEFAULT NULL COMMENT '审核时间',
                                `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
                                `reason` text  COMMENT '原因',
                                `creator` bigint DEFAULT NULL COMMENT '创建者ID',
                                `create_name` varchar(100)  DEFAULT NULL COMMENT '创建者姓名',
                                `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                `updater` bigint DEFAULT NULL COMMENT '修改者ID',
                                `update_name` varchar(100)  DEFAULT NULL COMMENT '修改者姓名',
                                `update_time` datetime DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                                PRIMARY KEY (`audit_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=238 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='网点审核表';

CREATE TABLE `tt_tc_upgrade_info` (
                                      `info_id` bigint NOT NULL AUTO_INCREMENT,
                                      `task_code` varchar(32)  NOT NULL COMMENT '任务编码',
                                      `container_id` bigint NOT NULL COMMENT '货柜ID',
                                      `container_name` varchar(32)  NOT NULL COMMENT '货柜名称',
                                      `chip_imei` varchar(255)  NOT NULL COMMENT '货柜IMEI码',
                                      `type_id` int NOT NULL COMMENT '类型ID',
                                      `type_name` varchar(32)  DEFAULT NULL COMMENT '类型名称',
                                      `agent_id` bigint NOT NULL COMMENT '代理ID',
                                      `agent_name` varchar(32)  NOT NULL COMMENT '代理名称',
                                      `site_id` bigint NOT NULL COMMENT '网点ID',
                                      `site_name` varchar(32)  NOT NULL COMMENT '网点名称',
                                      `online_status` int NOT NULL COMMENT '在线状态（只记录当时）',
                                      `file_id` bigint NOT NULL COMMENT '文件ID',
                                      `chip_type` varchar(2)  DEFAULT NULL COMMENT '芯片类型',
                                      `version` varchar(32)  DEFAULT NULL COMMENT '文件版本',
                                      `info_status` int DEFAULT '0' COMMENT '任务状态 0-待开始 1-进行中 2-已完成 3-已取消',
                                      `whether_retry` int DEFAULT '0' COMMENT '是否重试 0-否 1-是',
                                      `retry_times` int NOT NULL DEFAULT '0' COMMENT '重试次数',
                                      `start_time` datetime DEFAULT NULL COMMENT '开始时间',
                                      `close_time` datetime DEFAULT NULL COMMENT '结束时间',
                                      `use_time` datetime DEFAULT NULL COMMENT '使用时间',
                                      `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
                                      `remarks` text  COMMENT '备注',
                                      `creator` bigint DEFAULT NULL COMMENT '创建者ID',
                                      `create_name` varchar(100)  DEFAULT NULL COMMENT '创建者姓名',
                                      `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                      `updater` bigint DEFAULT NULL COMMENT '修改者ID',
                                      `update_name` varchar(100)  DEFAULT NULL COMMENT '修改者姓名',
                                      `update_time` datetime DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                                      PRIMARY KEY (`info_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=153 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='任务详情表';

CREATE TABLE `tt_tc_upgrade_task` (
                                      `task_code` varchar(32)  NOT NULL COMMENT '任务编码',
                                      `task_name` varchar(32)  NOT NULL COMMENT '任务名称',
                                      `file_id` bigint NOT NULL COMMENT '文件ID',
                                      `chip_type` varchar(2)  NOT NULL COMMENT '芯片类型',
                                      `version` varchar(32)  DEFAULT NULL COMMENT '文件版本',
                                      `task_status` int DEFAULT '0' COMMENT '任务状态 任务状态 0-待开始 1-进行中 2-已完成 3-已取消',
                                      `start_time` datetime DEFAULT NULL COMMENT '开始时间',
                                      `close_time` datetime DEFAULT NULL COMMENT '结束时间',
                                      `facility_nums` int DEFAULT NULL COMMENT '总设备数',
                                      `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
                                      `creator` bigint DEFAULT NULL COMMENT '创建者ID',
                                      `create_name` varchar(100)  DEFAULT NULL COMMENT '创建者姓名',
                                      `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                      `updater` bigint DEFAULT NULL COMMENT '修改者ID',
                                      `update_name` varchar(100)  DEFAULT NULL COMMENT '修改者姓名',
                                      `update_time` datetime DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                                      PRIMARY KEY (`task_code`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='升级任务表';

CREATE TABLE `tl_event_record` (
                                   `record_id` bigint NOT NULL AUTO_INCREMENT COMMENT '记录ID',
                                   `business_type` varchar(32)  NOT NULL DEFAULT '0' COMMENT '业务类型 0-系统业务',
                                   `event_data_id` bigint NOT NULL COMMENT '数据ID',
                                   `event_type` varchar(32)  NOT NULL DEFAULT '0' COMMENT '事件类型',
                                   `event_status` int NOT NULL COMMENT '数据状态',
                                   `event_status_name` varchar(32) COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态名称',
                                   `operate_id` bigint NOT NULL COMMENT '操作人ID',
                                   `operate_name` varchar(32) COLLATE utf8mb4_general_ci NOT NULL COMMENT '操作人姓名',
                                   `operate_belong_id` bigint NOT NULL COMMENT '操作人所属ID',
                                   `operate_belong_name` varchar(32) COLLATE utf8mb4_general_ci NOT NULL COMMENT '操作人所属人姓名',
                                   `operate_time` datetime NOT NULL COMMENT '操作时间',
                                   `sort` int DEFAULT NULL COMMENT '排序',
                                   `creator` bigint DEFAULT NULL COMMENT '创建人ID',
                                   `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                   `create_name` varchar(255)  DEFAULT NULL COMMENT '创建人姓名',
                                   `updater` bigint DEFAULT NULL COMMENT '修改人ID',
                                   `update_time` datetime DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                                   `update_name` varchar(255)  DEFAULT NULL COMMENT '修改人姓名',
                                   PRIMARY KEY (`record_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=822 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='事件记录表';

ALTER TABLE `t_upgrade_file` ADD COLUMN `pack` BLOB DEFAULT NULL COMMENT '安装包';
ALTER TABLE  `t_upgrade_file` ADD COLUMN `pack_size` varchar(32) DEFAULT NULL COMMENT '安装包大小' AFTER `version`;
ALTER TABLE  `t_upgrade_file` CHANGE COLUMN `facility_type` `chip_type` varchar(2) ;

ALTER TABLE `t_container` ADD COLUMN `file_id` bigint DEFAULT NULL COMMENT '文件ID' AFTER `qrcode`;
ALTER TABLE `t_container` ADD COLUMN `chip_type` varchar(2) DEFAULT NULL COMMENT '芯片类型' AFTER `file_id`;
ALTER TABLE `t_container` ADD COLUMN `version` varchar(32) DEFAULT NULL COMMENT '版本号' AFTER `chip_type`;

UPDATE product_agent set del_flag = 1 where product_id IN (select id FROM product where del_flag = 1);


-- 添加数据
insert into t_agent_site(site_id,agent_id,del_flag,creator,create_name,create_time) SELECT bb.site_id,bb.agent_id,'0','1','系统数据添加',NOW()
FROM
    (select b.site_id site_id ,b.agent_id agent_id FROM v3_belong b where b.belong_type = 13 AND NOT EXISTS (SELECT t.id FROM t_agent_site t where t.site_id = b.site_id) AND b.del_flag = 0) bb

INSERT INTO `sys_menu` VALUES (2151, '软件管理', 1094, 4, 'software', 'container/software/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-12-18 13:53:40', 'admin', '2024-12-18 13:55:15', '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2153, 'OTA', 1094, 5, 'ota', 'container/ota/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-12-23 10:08:08', 'admin', '2024-12-23 10:08:31', '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2154, '用户扫码', 1098, 6, 'userScan', 'statistics/user_scan/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-12-24 17:38:51', 'admin', '2024-12-25 11:22:59', '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2155, '新增', 2151, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'upgrade:file:add', '#', 'admin', '2024-12-25 19:17:49', '', NULL, '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2156, '导出', 2151, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'upgrade:file:export', '#', 'admin', '2024-12-25 19:18:39', '', NULL, '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2157, '编辑', 2151, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', 'upgrade:file:edit', '#', 'admin', '2024-12-25 19:19:18', '', NULL, '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2158, '删除', 2151, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', 'upgrade:file:delete', '#', 'admin', '2024-12-25 19:19:38', '', NULL, '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2159, '下载', 2151, 5, '', NULL, NULL, 1, 0, 'F', '0', '0', 'upgrade:file:down', '#', 'admin', '2024-12-26 10:50:33', '', NULL, '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2160, '查看货柜状态', 500, 5, '', NULL, NULL, 1, 0, 'F', '0', '0', 'monitor:operlog:cabinetStatus', '#', 'admin', '2024-12-27 17:07:08', '', NULL, '', 'SELECT', '', 'OTHER', '', 'GET');
INSERT INTO `sys_menu` VALUES (2161, '检测货柜状态', 500, 9, '', NULL, NULL, 1, 0, 'F', '0', '0', 'container:container:handleDetection', '#', 'admin', '2024-12-27 17:08:13', '', NULL, '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2162, '查看货柜状态', 1141, 8, '', NULL, NULL, 1, 0, 'F', '0', '0', 'container:container:handleDetection', '#', 'admin', '2024-12-27 17:09:14', 'admin', '2024-12-27 17:09:47', '', 'SELECT', 'container/container/cabinetStatus', 'OTHER', '', 'GET');
INSERT INTO `sys_menu` VALUES (2163, '新增任务', 2153, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'upgrade:ota:add', '#', 'admin', '2024-12-27 19:42:08', '', NULL, '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2164, '导出', 2153, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'upgrade:ota:export', '#', 'admin', '2024-12-27 19:42:36', '', NULL, '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2165, '详情', 2153, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', 'upgrade:ota:info', '#', 'admin', '2024-12-27 19:42:55', '', NULL, '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2166, '终止', 2153, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', 'upgrade:ota:stop', '#', 'admin', '2024-12-27 19:43:19', '', NULL, '', 'SELECT', '', 'OTHER', '', 'POST');

INSERT INTO `sys_dict_data` VALUES (248, 0, '00', '00', 'chip_type', NULL, 'default', 'N', '0', 'admin', '2024-12-25 14:14:39', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (249, 0, '06', '06', 'chip_type', NULL, 'default', 'N', '0', 'admin', '2024-12-25 14:14:45', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (250, 0, '待开始', '0', 'ota_task_status', NULL, 'default', 'N', '0', 'admin', '2024-12-27 11:12:27', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (251, 0, '进行中', '2', 'ota_task_status', 'text-warning', 'default', 'N', '0', 'admin', '2024-12-27 11:13:15', 'admin', '2025-01-04 14:26:00', NULL);
INSERT INTO `sys_dict_data` VALUES (252, 0, '已完成', '3', 'ota_task_status', 'text-over', 'default', 'N', '0', 'admin', '2024-12-27 11:13:31', 'admin', '2025-01-04 14:26:09', NULL);
INSERT INTO `sys_dict_data` VALUES (253, 0, '已取消', '4', 'ota_task_status', 'text-muted', 'default', 'N', '0', 'admin', '2024-12-27 11:13:44', 'admin', '2025-01-04 14:26:26', NULL);
INSERT INTO `sys_dict_data` VALUES (254, 0, '已就绪', '1', 'ota_task_status', 'text-success', 'default', 'N', '0', 'admin', '2024-12-27 11:15:22', 'admin', '2025-01-04 14:26:36', NULL);

INSERT INTO `sys_dict_type` VALUES (128, '芯片类型', 'chip_type', '0', 'admin', '2024-12-25 14:13:48', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (129, 'OTA任务状态', 'ota_task_status', '0', 'admin', '2024-12-27 11:12:01', '', NULL, NULL);


INSERT INTO tc_site_scale_config (scale_ratio,scale_year,site_id,`status`,creator,create_name,create_time) VALUES (20,1,80,0,144,'云享-彭申满','2024-12-12 10:06:34');
INSERT INTO tc_site_scale_config (scale_ratio,scale_year,site_id,`status`,creator,create_name,create_time) VALUES (25,2,80,0,144,'云享-彭申满','2024-12-12 10:06:34');
INSERT INTO tc_site_scale_config (scale_ratio,scale_year,site_id,`status`,creator,create_name,create_time) VALUES (30,3,80,0,144,'云享-彭申满','2024-12-12 10:06:34');
INSERT INTO tc_site_scale_config (scale_ratio,scale_year,site_id,`status`,creator,create_name,create_time) VALUES (0,4,80,0,144,'云享-彭申满','2024-12-12 10:06:34');


INSERT INTO tc_site_scale_config (scale_ratio,scale_year,site_id,`status`,creator,create_name,create_time) VALUES (20,1,82,0,144,'云享-彭申满','2024-12-16 11:21:15');
INSERT INTO tc_site_scale_config (scale_ratio,scale_year,site_id,`status`,creator,create_name,create_time) VALUES (25,2,82,0,144,'云享-彭申满','2024-12-16 11:21:15');
INSERT INTO tc_site_scale_config (scale_ratio,scale_year,site_id,`status`,creator,create_name,create_time) VALUES (30,3,82,0,144,'云享-彭申满','2024-12-16 11:21:15');
INSERT INTO tc_site_scale_config (scale_ratio,scale_year,site_id,`status`,creator,create_name,create_time) VALUES (0,4,82,0,144,'云享-彭申满','2024-12-16 11:21:15');

update t_container con SET manager_name = (select site_name from t_site sit where con.manager_id = sit.id)

CREATE TABLE `tl_text_record` (
                                  `text_id` bigint NOT NULL AUTO_INCREMENT COMMENT '记录ID',
                                  `text_type` int DEFAULT '0' COMMENT '文本类型 0-其他 ',
                                  `text_title` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '文本标题',
                                  `text_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '文本内容',
                                  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
                                  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT '' COMMENT '创建者',
                                  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
                                  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT '' COMMENT '更新者',
                                  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                  PRIMARY KEY (`text_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=283 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='文本记录表';

ALTER TABLE t_container DROP chip_type;
ALTER TABLE t_container DROP file_id;