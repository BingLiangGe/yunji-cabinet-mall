-- 日志系统menu 添加字段
ALTER TABLE sys_menu ADD operate_type	VARCHAR(20) DEFAULT 'SELECT'  NOT NULL COMMENT "操作类型:INSERT DELETE UPDATE SELECT" AFTER `remark`;
ALTER TABLE sys_menu ADD request_uri	VARCHAR(50) DEFAULT ''  COMMENT "后端请求URI" AFTER `operate_type`;
ALTER TABLE sys_menu ADD relative_uri	VARCHAR(50) DEFAULT ''  NOT NULL COMMENT "相关URI" AFTER `request_uri`;
ALTER TABLE sys_menu ADD table_name	VARCHAR(50) DEFAULT ''  NOT NULL COMMENT "表名" AFTER `relative_uri`;
ALTER TABLE sys_menu ADD request_type	VARCHAR(20) DEFAULT 'POST'  NOT NULL COMMENT "请求方式" AFTER `table_name`;
ALTER TABLE t_container_cell ADD INDEX idx_cell_cid (container_id);
-- 网点年限分润配置
CREATE TABLE `tc_site_scale_config` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `scale_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '名称',
  `scale_ratio` decimal(16,4) NOT NULL DEFAULT '0.0000' COMMENT '分成比例',
  `scale_year` int NOT NULL COMMENT '年',
  `status` int NOT NULL DEFAULT '0' COMMENT '0-启动 1-停用',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `site_id` bigint DEFAULT NULL COMMENT '网点ID',
  `audit_id` bigint DEFAULT NULL COMMENT '审核ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=85 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC;

-- 订单加上优惠总金额
ALTER TABLE t_order ADD coupon_amount	decimal DEFAULT '0.0000'  NOT NULL COMMENT "优惠券折扣总金额" AFTER `minus_amount`;

-- 售卖柜格子加上状态更新时间
ALTER TABLE t_container_cell ADD COLUMN status_update_time datetime DEFAULT CURRENT_TIMESTAMP NOT NULL COMMENT '状态最后更新时间' AFTER `status`;
-- 售卖柜格子加上发送消息状态
ALTER TABLE t_container_cell ADD COLUMN `send_status` int DEFAULT '0' COMMENT '消息发送 0-未发送 1-已发送' AFTER `status_update_time`;
-- 所属单位 增加库存开关状态
ALTER TABLE v3_belong ADD COLUMN `stock_status` int DEFAULT '0' COMMENT "库存开关 0-关闭 1-开启" AFTER `scale_type`;
-- 增加订单大类
ALTER TABLE t_trade ADD trade_mode int DEFAULT '0' COMMENT '0-订单 1-提现 2-退款' AFTER trade_type;
UPDATE t_trade SET trade_mode = (case trade_type when 11 then 0	when 21 then 0 when 23 then 0 when 27 then 0 when 24 then 2 when 26 then 2 when 28 then 2 when 13 then 1 END );

CREATE TABLE `tt_malfunction_feedback` (
  `feedback_id` bigint NOT NULL AUTO_INCREMENT COMMENT '反馈ID',
  `user_id` bigint NOT NULL COMMENT '反馈用户ID',
  `user_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '反馈用户类型',
  `user_name` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '反馈用户名称',
  `phone_number` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '反馈用户手机号',
  `chip_imei` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '货柜IMEI码',
  `qrcode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '货柜二维码',
  `container_id` bigint NOT NULL COMMENT '货柜ID',
  `container_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '货柜名称',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '内容',
  `album_pics` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '画册图片，连产品图片限制为5张，以逗号分割',
  `site_id` bigint NOT NULL COMMENT '网点ID',
  `site_name` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '网点名称',
  `site_tel` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '网点电话',
  `agent_id` bigint NOT NULL COMMENT '代理ID',
  `agent_name` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '代理名称',
  `agent_tel` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '代理电话',
  `feedback_status` int DEFAULT '0' COMMENT '反馈状态 0-待处理 1-已处理 2-忽略',
  `malfunction_id` int DEFAULT NULL COMMENT '故障ID ',
  `deal_time` datetime DEFAULT NULL COMMENT '处理时间',
  `del_flag` int DEFAULT '0' COMMENT '删除状态  (0:未删除;1:已删除;)',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`feedback_id`)
) ENGINE=InnoDB AUTO_INCREMENT=103 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='用户反馈表';

CREATE TABLE `tt_malfunction`(
  `malfunction_id` bigint NOT NULL AUTO_INCREMENT COMMENT '故障ID',
  `malfunction_name` VARCHAR(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '故障名',
  `malfunction_explain` VARCHAR(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '故障说明',
  `sort` int DEFAULT  NULL COMMENT '排序',
  `del_flag` int DEFAULT '0' COMMENT '删除状态  (0:未删除;1:已删除;)',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
	PRIMARY KEY (`malfunction_id`)
)ENGINE=InnoDB AUTO_INCREMENT=99 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='故障基础信息表';

CREATE TABLE `tt_suggest`(
  `suggest_id` bigint NOT NULL AUTO_INCREMENT COMMENT '建议ID',
  `content` VARCHAR(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '内容',
  `user_id` bigint DEFAULT NULL COMMENT '建议人ID',
  `user_type` VARCHAR(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '建议人类型',
  `user_name` VARCHAR(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '建议人名称',
  `phone_number` VARCHAR(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '建议人手机号',
  `del_flag` int DEFAULT '0' COMMENT '删除状态  (0:未删除;1:已删除;)',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
	PRIMARY KEY (`suggest_id`)
)ENGINE=InnoDB AUTO_INCREMENT=99 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='建议基础信息表';

ALTER TABLE t_refund ADD COLUMN product_exists int DEFAULT NULL COMMENT '是否有商品 0-否 1-是' AFTER `apply_reason`;
ALTER TABLE t_refund ADD COLUMN open_status int DEFAULT NULL COMMENT '柜门是否关闭 0-已关闭 1-未关闭' AFTER `product_exists`;

CREATE TABLE `tl_maintain` (
  `maintain_id` bigint NOT NULL AUTO_INCREMENT COMMENT '维护ID',
  `staff_id` bigint NOT NULL COMMENT '员工ID',
  `staff_name` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '员工姓名',
  `staff_tel` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '员工手机号',
  `container_id` bigint NOT NULL COMMENT '货柜ID',
  `chip_imei` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '芯片Imei',
  `cargo_nums` int DEFAULT NULL COMMENT '补货数量',
  `maintain_type` int NOT NULL COMMENT '维护类型',
  `start_time` datetime DEFAULT NULL COMMENT '开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '结束时间',
  `maintain_status` int NOT NULL DEFAULT '0' COMMENT '维护状态 0-未完成 1-已完成',
  `del_flag` int DEFAULT '0' COMMENT '删除状态  (0:未删除;1:已删除;)',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`maintain_id`)
) ENGINE=InnoDB AUTO_INCREMENT=117 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='货柜维护记录表';


CREATE TABLE `tl_fill_cargo_info` (
  `info_id` bigint NOT NULL AUTO_INCREMENT COMMENT '详情ID',
  `maintain_id` bigint NOT NULL COMMENT '维护ID',
  `ordinal` int NOT NULL COMMENT '格子序号',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `product_name` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '商品名称',
  `album_pics` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '商品图片',
  `price` decimal(10,4) NOT NULL DEFAULT '0.0000' COMMENT '原价',
  `discount_price` decimal(10,4) NOT NULL DEFAULT '0.0000' COMMENT '折扣价',
  `del_flag` int DEFAULT '0' COMMENT '删除状态  (0:未删除;1:已删除;)',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`info_id`)
) ENGINE=InnoDB AUTO_INCREMENT=157 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='补货详情';

-- 将1.2版本之前的交易单用户ID 改为与1.2版本一致
UPDATE t_trade tra SET user_id = IF(user_type = 11,(select age.id from s_agent_user age where age.agent_id = tra.user_id),(select sit.site_id from t_manager_site sit where sit.manager_id =tra.user_id)) WHERE
tra.create_time < '2024-10-12 00:00:00';

ALTER TABLE t_site ADD COLUMN `site_scale_dates` datetime DEFAULT NULL COMMENT '网点分成合同开始日期' AFTER `status`;
ALTER TABLE t_site ADD COLUMN `site_scale_datee` datetime DEFAULT NULL COMMENT '网点分成合同结束日期' AFTER `site_scale_dates`;


ALTER TABLE t_site_audit ADD COLUMN `site_scale_dates` datetime DEFAULT NULL COMMENT '网点分成合同开始日期' AFTER `scale`;
ALTER TABLE t_site_audit ADD COLUMN `site_scale_datee` datetime DEFAULT NULL COMMENT '网点分成合同结束日期' AFTER `site_scale_dates`;

ALTER TABLE t_site_detail ADD COLUMN `site_scale_dates` datetime DEFAULT NULL COMMENT '网点分成合同开始日期' AFTER `scale`;
ALTER TABLE t_site_detail ADD COLUMN `site_scale_datee` datetime DEFAULT NULL COMMENT '网点分成合同结束日期' AFTER `site_scale_dates`;

CREATE TABLE `tc_captcha_pics`(
  `pics_id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `pics_name` varchar(25) DEFAULT NULL COMMENT '名称',
  `path` varchar(255) DEFAULT NULL COMMENT '路径',
  `status` int DEFAULT '0' COMMENT '状态 0-启用 1-停用',
  `del_flag` int DEFAULT '0' COMMENT '删除状态  (0:未删除;1:已删除;)',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
	PRIMARY KEY (`pics_id`)
)ENGINE=InnoDB AUTO_INCREMENT=99 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='图片验证码';

-- 删除库存数据 仅1.3上线执行
DELETE FROM v3_storage_ticket;
DELETE FROM v3_storage_records;
DELETE FROM v3_stock_table;
DELETE FROM v3_stocktake_table;
DELETE FROM v3_stocktake_info;
DELETE FROM v3_repair_ticket;
DELETE FROM v3_repair_info;
DELETE FROM v3_discard_ticket;
DELETE FROM v3_discard_info;
DELETE FROM v3_allocate_ticket;
DELETE FROM v3_allocate_info;



INSERT INTO `sys_menu` VALUES (2100, '滑动验证码', 1, 100, 'slide', 'system/slide/index.vue', NULL, 1, 0, 'C', '0', '0', '', 'component', 'admin', '2024-10-22 11:47:04', 'admin', '2024-10-22 11:50:02', '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2102, '库存管理', 2036, 0, 'inmanagement', 'inventory/management/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-10-25 15:04:58', 'admin', '2024-11-21 15:58:48', '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2103, '钱包查询', 1174, 3, 'wallet', 'transaction/wallet/index.vue', NULL, 1, 1, 'C', '0', '0', '', '#', 'admin', '2024-10-26 14:11:35', 'admin', '2024-10-26 14:11:49', '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2104, '钱包流水', 1174, 4, 'wallet_flow', 'transaction/flow/index.vue', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-10-26 15:38:32', 'admin', '2024-11-22 10:47:51', '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2105, '反馈建议', 0, 10, 'feedback', NULL, NULL, 1, 0, 'M', '0', '0', '', 'tab', 'admin', '2024-10-30 17:01:25', 'admin', '2024-10-30 17:11:47', '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2106, '故障反馈', 2105, 1, 'faultList', 'feedback/feedback/feedback.vue', NULL, 1, 1, 'C', '0', '0', '', '#', 'admin', '2024-10-30 17:03:27', 'admin', '2024-10-30 17:17:15', '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2107, '建议反馈', 2105, 2, 'suggessionList', 'feedback/suggestion/suggestion.vue', NULL, 1, 1, 'C', '0', '0', '', '#', 'admin', '2024-10-30 17:05:05', 'admin', '2024-11-01 14:41:56', '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2108, '故障类型', 2105, 3, 'faultTypeList', 'feedback/faultType/faultType.vue', NULL, 1, 1, 'C', '0', '0', '', '#', 'admin', '2024-10-30 17:07:14', 'admin', '2024-10-30 17:17:04', '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2109, '优惠券', 1091, 0, 'coupon', 'marketing/coupon/index', NULL, 1, 0, 'C', '0', '0', 'marketing:coupon:list', '#', 'admin', '2024-11-04 10:00:13', 'admin', '2024-11-04 10:01:01', '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2110, '优惠券新增', 2109, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'coupon:add', '#', 'admin', '2024-11-04 11:19:17', 'admin', '2024-11-14 15:00:29', '', 'INSERT', '/couponTmpl/create', '/couponTmpl/get', 'tt_cp_coupon_tmpl', 'PUT');
INSERT INTO `sys_menu` VALUES (2111, '优惠券删除', 2109, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'coupon:remove', '#', 'admin', '2024-11-04 17:14:52', 'admin', '2024-11-14 15:00:51', '', 'DELETE', '/couponTmpl/remove', '/couponTmpl/get', 'tt_cp_coupon_tmpl', 'DELETE');
INSERT INTO `sys_menu` VALUES (2112, '提前开始', 2109, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', 'coupon:start', '#', 'admin', '2024-11-04 18:13:17', 'admin', '2024-11-14 15:34:51', '', 'UPDATE', '/couponTmpl/modifyStatus', '/couponTmpl/get', 'tt_cp_coupon_tmpl', 'POST');
INSERT INTO `sys_menu` VALUES (2113, '提前结束', 2109, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', 'coupon:over', '#', 'admin', '2024-11-04 18:13:50', 'admin', '2024-11-14 15:35:11', '', 'UPDATE', '/couponTmpl/modifyStatus', '/couponTmpl/get', 'tt_cp_coupon_tmpl', 'POST');
INSERT INTO `sys_menu` VALUES (2114, '优惠券撤回', 2109, 5, '', NULL, NULL, 1, 0, 'F', '0', '0', 'coupon:back', '#', 'admin', '2024-11-04 18:28:48', 'admin', '2024-11-14 15:35:34', '', 'UPDATE', '/couponTmpl/modifyRecall', '/couponTmpl/get', 'tt_cp_coupon_tmpl', 'POST');
INSERT INTO `sys_menu` VALUES (2115, '优惠券编辑', 2109, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'coupon:edit', '#', 'admin', '2024-11-05 09:33:17', 'admin', '2024-11-14 15:01:12', '', 'UPDATE', '/couponTmpl/modify', '/couponTmpl/get', 'tt_cp_coupon_tmpl', 'POST');
INSERT INTO `sys_menu` VALUES (2116, '优惠券详情', 2109, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'coupon:detail', '#', 'admin', '2024-11-05 10:52:41', 'admin', '2024-11-14 15:33:54', '', 'SELECT', '/couponTmpl/get', '/couponTmpl/get', 'tt_cp_coupon_tmpl', 'GET');
INSERT INTO `sys_menu` VALUES (2117, '出厂货柜', 1094, 1, 'container_factory', 'container/container_factory/index', NULL, 1, 0, 'C', '0', '0', 'container:container_factory:list', '#', 'admin', '2024-11-12 10:45:16', 'admin', '2024-11-12 10:45:38', '', 'SELECT', '', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2118, '删除故障反馈', 2106, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', '', '#', 'admin', '2024-11-13 19:46:53', 'admin', '2024-11-14 10:24:39', '', 'DELETE', '/container/feedback/delete', '/container/feedback/getInfo', 'tt_malfunction_feedback', 'DELETE');
INSERT INTO `sys_menu` VALUES (2119, '故障反馈详情', 2106, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', '', '#', 'admin', '2024-11-13 19:49:22', 'admin', '2024-11-18 14:31:54', '', 'SELECT', '/container/feedback/getInfo', '/container/feedback/getInfo', 'tt_malfunction_feedback', 'GET');
INSERT INTO `sys_menu` VALUES (2120, '处理故障反馈', 2106, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', '', '#', 'admin', '2024-11-13 19:49:59', 'admin', '2024-11-18 16:05:28', '', 'UPDATE', '/container/feedback/handle', '/container/feedback/getInfo', 'tt_malfunction_feedback', 'POST');
INSERT INTO `sys_menu` VALUES (2121, '导出故障反馈', 2106, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', '', '#', 'admin', '2024-11-13 19:50:35', 'admin', '2024-11-18 14:32:01', '', 'SELECT', '/container/feedback/export', '/container/feedback/getInfo', 'tt_malfunction_feedback', 'POST');
INSERT INTO `sys_menu` VALUES (2122, '删除', 2117, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', '', '#', 'admin', '2024-11-14 15:48:23', 'admin', '2024-11-14 15:49:43', '', 'DELETE', '/container/container', '/container/container/get', 't_container', 'DELETE');
INSERT INTO `sys_menu` VALUES (2123, '修改', 2117, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', NULL, '#', 'admin', '2024-11-14 15:50:21', '', NULL, '', 'UPDATE', '/container/container', '/container/container/get', 't_container', 'PUT');
INSERT INTO `sys_menu` VALUES (2124, '详情', 2117, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', NULL, '#', 'admin', '2024-11-14 15:50:50', '', NULL, '', 'SELECT', '/container/container/get', '/container/container/get', 't_container', 'GET');
INSERT INTO `sys_menu` VALUES (2125, '导出', 2117, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', NULL, '#', 'admin', '2024-11-14 15:51:32', '', NULL, '', 'SELECT', '', '/container/container/get', 't_container', 'POST');
INSERT INTO `sys_menu` VALUES (2126, '解绑', 2117, 6, '', NULL, NULL, 1, 0, 'F', '0', '0', '', '#', 'admin', '2024-11-14 15:52:10', 'admin', '2024-11-14 15:52:31', '', 'UPDATE', '/container/container/unbindCabinet', '/container/container/get', 't_container', 'GET');
INSERT INTO `sys_menu` VALUES (2127, '退款', 1135, 6, '', NULL, NULL, 1, 0, 'F', '0', '0', NULL, '#', 'admin', '2024-11-14 16:06:54', '', NULL, '', 'SELECT', '/container/refund/operateRefund', '/container/order', 't_refund', 'GET');
INSERT INTO `sys_menu` VALUES (2128, '订单详情', 1182, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', NULL, '#', 'admin', '2024-11-14 16:09:33', '', NULL, '', 'SELECT', '/container/order', '/container/order', 't_order', 'GET');
INSERT INTO `sys_menu` VALUES (2129, '导出', 1182, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', NULL, '#', 'admin', '2024-11-14 16:10:22', '', NULL, '', 'SELECT', '/container/order/export', '/container/order', 't_order', 'POST');
INSERT INTO `sys_menu` VALUES (2130, '驳回退款', 1182, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', NULL, '#', 'admin', '2024-11-14 16:11:05', '', NULL, '', 'UPDATE', '/container/refund/rejectRefund', '/container/order', 't_order', 'GET');
INSERT INTO `sys_menu` VALUES (2131, '同意退款', 1182, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', NULL, '#', 'admin', '2024-11-14 16:11:57', '', NULL, '', 'UPDATE', '/container/refund/agreeRefund', '/container/order', 't_order', 'GET');
INSERT INTO `sys_menu` VALUES (2132, '审核通过', 2046, 6, '', NULL, NULL, 1, 0, 'F', '0', '0', NULL, '#', 'admin', '2024-11-14 17:34:15', '', NULL, '', 'UPDATE', '/storage/discard/acceptAudit', '/storage/discard', 'v3_discard_ticket', 'GET');
INSERT INTO `sys_menu` VALUES (2133, '审核驳回', 2046, 6, '', NULL, NULL, 1, 0, 'F', '0', '0', NULL, '#', 'admin', '2024-11-14 17:35:03', '', NULL, '', 'UPDATE', '/storage/discard/rejectAudit', '/storage/discard', 'v3_discard_ticket', 'GET');
INSERT INTO `sys_menu` VALUES (2134, '撤回', 2046, 7, '', NULL, NULL, 1, 0, 'F', '0', '0', NULL, '#', 'admin', '2024-11-14 17:35:53', '', NULL, '', 'UPDATE', '/storage/discard/cancel', '/storage/discard', 'v3_discard_ticket', 'PUT');
INSERT INTO `sys_menu` VALUES (2135, '审核通过', 2047, 6, '', NULL, NULL, 1, 0, 'F', '0', '0', NULL, '#', 'admin', '2024-11-14 17:38:06', '', NULL, '', 'UPDATE', '/storage/stockTake/acceptAudit', '/storage/stockTake', 'v3_stocktake_table', 'GET');
INSERT INTO `sys_menu` VALUES (2136, '审核驳回', 2047, 7, '', NULL, NULL, 1, 0, 'F', '0', '0', NULL, '#', 'admin', '2024-11-14 17:38:58', '', NULL, '', 'UPDATE', '/storage/stockTake/rejectAudit', '/storage/stockTake', 'v3_stocktake_table', 'GET');
INSERT INTO `sys_menu` VALUES (2137, '撤回', 2047, 8, '', NULL, NULL, 1, 0, 'F', '0', '0', NULL, '#', 'admin', '2024-11-14 17:40:02', '', NULL, '', 'SELECT', '/storage/stockTake/cancel', '/storage/stockTake', 'v3_stocktake_table', 'PUT');
INSERT INTO `sys_menu` VALUES (2138, '入库详情', 2039, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', '', '#', 'admin', '2024-11-19 14:14:49', 'admin', '2024-11-19 14:15:40', '', 'SELECT', '/storage/ticket', '/storage/ticket', 'v3_storage_ticket', 'GET');
INSERT INTO `sys_menu` VALUES (2140, '出库单详情', 2040, 5, '', NULL, NULL, 1, 0, 'F', '0', '0', '', '#', 'admin', '2024-11-19 14:23:30', 'admin', '2024-11-19 14:24:03', '', 'SELECT', '/storage/ticket', '/storage/ticket', 'v3_storage_ticket', 'GET');
INSERT INTO `sys_menu` VALUES (2141, '调拨单详情', 2041, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', '', '#', 'admin', '2024-11-19 14:25:24', 'admin', '2024-11-19 14:25:41', '', 'SELECT', '/storage/allocate', '/storage/allocate', 'v3_allocate_ticket', 'GET');
INSERT INTO `sys_menu` VALUES (2142, '坏返单详情', 2043, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', '', '#', 'admin', '2024-11-19 14:27:33', 'admin', '2024-11-19 14:28:11', '', 'SELECT', '/storage/repair', '/storage/repair', 'v3_repair_ticket', 'GET');
INSERT INTO `sys_menu` VALUES (2143, '报废详情', 2046, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', '', '#', 'admin', '2024-11-19 14:32:32', 'admin', '2024-11-19 14:34:46', '', 'SELECT', '/storage/discard', '/storage/discard', 'v3_discard_ticket', 'GET');
INSERT INTO `sys_menu` VALUES (2144, '盘点单详情', 2047, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', '', '#', 'admin', '2024-11-19 14:40:52', 'admin', '2024-11-19 14:41:19', '', 'SELECT', '/storage/stockTake', '/storage/stockTake', 'v3_stocktake_table', 'GET');
INSERT INTO `sys_menu` VALUES (2145, '导出钱包列表', 2103, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'transaction:wallet:export', '#', 'admin', '2024-11-22 16:14:26', '', NULL, '', 'SELECT', 'container/belong/walletExport', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2147, '库存流水导出', 2048, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:flow:export', '#', 'admin', '2024-11-22 16:19:25', '', NULL, '', 'SELECT', 'storage/records/export', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2148, '库存管理导出', 2102, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:management:export', '#', 'admin', '2024-11-22 16:20:08', '', NULL, '', 'SELECT', 'storage/stock/export', 'OTHER', '', 'POST');
INSERT INTO `sys_menu` VALUES (2149, '导出库存查询', 2038, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:query:export', '#', 'admin', '2024-11-22 16:22:04', '', NULL, '', 'SELECT', 'storage/stock/export', 'OTHER', '', 'POST');


INSERT INTO `sys_dict_data` VALUES (230, 0, '已到账', '0', 'transaction_flow_status', NULL, 'default', 'N', '0', 'admin', '2024-10-29 13:57:05', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (231, 0, '已退款', '1', 'transaction_flow_status', NULL, 'default', 'N', '0', 'admin', '2024-10-29 13:57:13', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (232, 0, '退款中', '2', 'transaction_flow_status', NULL, 'default', 'N', '0', 'admin', '2024-10-29 13:57:21', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (233, 0, '已提现', '3', 'transaction_flow_status', NULL, 'default', 'N', '0', 'admin', '2024-10-29 13:57:36', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (234, 0, '提现失败', '4', 'transaction_flow_status', NULL, 'default', 'N', '0', 'admin', '2024-10-29 13:57:46', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (235, 0, '待开始', '0', 'coupon_type', NULL, 'primary', 'N', '0', 'admin', '2024-11-04 10:44:26', 'admin', '2024-11-04 10:52:23', NULL);
INSERT INTO `sys_dict_data` VALUES (236, 1, '进行中', '1', 'coupon_type', NULL, 'success', 'N', '0', 'admin', '2024-11-04 10:44:54', 'admin', '2024-11-04 10:52:29', NULL);
INSERT INTO `sys_dict_data` VALUES (237, 2, '已结束', '2', 'coupon_type', NULL, 'info', 'N', '0', 'admin', '2024-11-04 10:45:41', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (238, 0, '商品首页', 'home', 'coupon_pop_pages', NULL, 'default', 'N', '0', 'admin', '2024-11-06 14:32:58', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (239, 1, '新增', 'INSERT', 'sys_operation_menu_type', NULL, 'default', 'N', '0', 'admin', '2024-11-13 19:39:50', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (240, 2, '修改', 'UPDATE', 'sys_operation_menu_type', NULL, 'default', 'N', '0', 'admin', '2024-11-13 19:40:11', 'admin', '2024-11-13 19:40:55', NULL);
INSERT INTO `sys_dict_data` VALUES (241, 0, '删除', 'DELETE', 'sys_operation_menu_type', NULL, 'default', 'N', '0', 'admin', '2024-11-13 19:40:24', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (242, 3, '查询', 'SELECT', 'sys_operation_menu_type', NULL, 'default', 'N', '0', 'admin', '2024-11-13 19:40:48', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (243, 0, 'POST', 'POST', 'sys_operation_request_type', NULL, 'default', 'N', '0', 'admin', '2024-11-15 09:47:24', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (244, 0, 'PUT', 'PUT', 'sys_operation_request_type', NULL, 'default', 'N', '0', 'admin', '2024-11-15 09:47:33', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (245, 0, 'GET', 'GET', 'sys_operation_request_type', NULL, 'default', 'N', '0', 'admin', '2024-11-15 09:47:41', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (246, 0, 'DELETE', 'DELETE', 'sys_operation_request_type', NULL, 'default', 'N', '0', 'admin', '2024-11-15 09:47:58', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (247, 3, '按年限', '3', 'staff_scale', 'text-success', 'default', 'N', '0', 'admin', '2024-11-16 18:01:10', 'admin', '2024-11-16 18:02:12', NULL);

INSERT INTO `sys_dict_type` VALUES (123, '钱包流水交易状态', 'transaction_flow_status', '0', 'admin', '2024-10-29 13:56:47', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (124, '优惠券状态', 'coupon_type', '0', 'admin', '2024-11-04 10:43:36', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (125, '优惠券弹窗页面设置', 'coupon_pop_pages', '0', 'admin', '2024-11-06 14:31:43', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (126, '按钮操作类型', 'sys_operation_menu_type', '0', 'admin', '2024-11-13 19:39:16', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (127, '请求类型', 'sys_operation_request_type', '0', 'admin', '2024-11-15 09:46:17', '', NULL, NULL);

INSERT INTO `sys_role_menu` VALUES (2, 2102);

INSERT INTO `sys_job` VALUES (105, '超三天未补货提醒', 'DEFAULT', 'cabinetTask.fillCargo', '* 0/5 * * * ?', '1', '0', '1', 'admin', '2024-11-02 17:34:53', 'admin', '2024-11-29 09:18:03', '');
INSERT INTO `sys_job` VALUES (106, '网点按年限分润', 'DEFAULT', 'belongTask.siteScale', '* 0/2 * * * ?', '1', '0', '1', 'admin', '2024-11-25 18:09:26', 'admin', '2024-12-02 11:39:04', '');