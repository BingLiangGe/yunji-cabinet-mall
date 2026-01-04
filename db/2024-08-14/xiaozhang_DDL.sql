CREATE TABLE `v3_belong`  (
                              `belong_id` bigint NOT NULL AUTO_INCREMENT COMMENT '所属ID',
                              `belong_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所属名称',
                              `belong_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所属类型(00:平台;11:代理;13:网点)',
                              `parent_id` bigint NULL DEFAULT NULL COMMENT '父级所属ID',
                              `agent_mode` int NULL DEFAULT -1 COMMENT '代理模式(0:合作代理;1:自营代理)',
                              `agent_id` bigint NULL DEFAULT NULL COMMENT '代理ID',
                              `site_id` bigint NULL DEFAULT NULL COMMENT '网点ID',
                              `user_id` bigint NULL DEFAULT NULL COMMENT '用户ID(单一主账户有效)',
                              `earn_amount` decimal(16, 4) NULL DEFAULT 0.0000 COMMENT '累计收益',
                              `cash_amount` decimal(16, 4) NULL DEFAULT 0.0000 COMMENT '提现收益',
                              `remain_amount` decimal(16, 4) NULL DEFAULT 0.0000 COMMENT '账户余额',
                              `frozen_amount` decimal(16, 4) NULL DEFAULT 0.0000 COMMENT '冻结金额',
                              `refund_amount` decimal(16, 4) NULL DEFAULT 0.0000 COMMENT '退款金额',
                              `custom_price` int NULL DEFAULT 0 COMMENT '自定义价格(0:关闭;1:开启 默认:0关闭)',
                              `scale_type` int NULL DEFAULT 0 COMMENT '分成类型(0:不分成;1:按金额比例;2:按固定金额; 默认:0关闭)',
                              `scale_ratio` decimal(16, 4) NULL DEFAULT 0.0000 COMMENT '分成比例/每笔金额',
                              `deduct_ratio` decimal(16, 4) NULL DEFAULT 0.0000 COMMENT '扣除比例/扣除金额',
                              `del_flag` int NULL DEFAULT 0 COMMENT '删除状态  (0:未删除;1:已删除;)',
                              `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '备注信息',
                              `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
                              `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人姓名',
                              `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
                              `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
                              `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人姓名',
                              `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
                              PRIMARY KEY (`belong_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户所属表' ROW_FORMAT = Dynamic;

ALTER TABLE `sys_user` ADD COLUMN `belong_id` bigint NULL COMMENT '所属ID' AFTER `user_type`;

ALTER TABLE `sys_role` ADD COLUMN `belong_id` bigint NULL COMMENT '所属ID' AFTER `role_sort`;

ALTER TABLE `template` MODIFY COLUMN `template_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '模板名称' AFTER `template_id`;
ALTER TABLE `template` ADD COLUMN `belong_id` bigint NULL COMMENT '所属ID' AFTER `template_name`;

ALTER TABLE `product_agent` ADD COLUMN `belong_id` bigint NULL COMMENT '所属ID' AFTER `user_type`;
ALTER TABLE `product_agent` ADD COLUMN `earn_amount` decimal(10, 4) NULL COMMENT '累计收益' AFTER `each_amount`;

ALTER TABLE `product_agent` MODIFY COLUMN `product_id` int NULL DEFAULT NULL COMMENT '商品ID' AFTER `manager_id`;
ALTER TABLE `product_agent` MODIFY COLUMN `price` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '价格' AFTER `product_id`;
ALTER TABLE `product_agent` MODIFY COLUMN `cost_price` decimal(10,  2) NULL DEFAULT 0.00 COMMENT '成本价' AFTER `price`;
ALTER TABLE `product_agent` MODIFY COLUMN `discount_price` decimal(10,  2) NULL DEFAULT 0.00 COMMENT '折扣价' AFTER `cost_price`;
ALTER TABLE `product_agent` MODIFY COLUMN `agent_price` decimal(10,  4) NULL DEFAULT 0.0000 COMMENT '代理定价' AFTER `discount_price`;
ALTER TABLE `product_agent` MODIFY COLUMN `manager_price` decimal(10,  4) NULL DEFAULT 0.0000 COMMENT '网点/经理用户定价' AFTER `agent_price`;
ALTER TABLE `product_agent` MODIFY COLUMN `each_amount` decimal(10,  4) NULL DEFAULT 0.0000 COMMENT '单笔分润金额' AFTER `manager_price`;
ALTER TABLE `product_agent` MODIFY COLUMN `status` int NULL DEFAULT 0 COMMENT '授权状态(0:正常;1:停用)' AFTER `earn_amount`;
ALTER TABLE `product_agent` MODIFY COLUMN `appoint_status` int NULL DEFAULT 0 COMMENT '指定状态(0:全部:1:指定)' AFTER `status`;
ALTER TABLE `product_agent` MODIFY COLUMN `accredit_status` int NULL DEFAULT 0 COMMENT '网点授权状态(0:授权;1:未授权)' AFTER `appoint_status`;
ALTER TABLE `product_agent` MODIFY COLUMN `change_status` int NULL DEFAULT 0 COMMENT '修改状态(0:未修改;1:已修改)' AFTER `accredit_status`;
ALTER TABLE `product_agent` MODIFY COLUMN `del_flag` int NULL DEFAULT 0 COMMENT '删除状态(0:未删除;1:已删除)' AFTER `change_status`;

ALTER TABLE `s_agent_user` ADD COLUMN `belong_id` bigint NULL COMMENT '所属ID' AFTER `id`;

ALTER TABLE `t_site` ADD COLUMN `belong_id` bigint NULL COMMENT '所属ID' AFTER `id`;

ALTER TABLE `t_staff_site` ADD COLUMN `belong_id` bigint NULL COMMENT '所属ID' AFTER `id`;

ALTER TABLE `t_container` ADD COLUMN `belong_id` bigint NULL COMMENT '所属ID' AFTER `container_id`;

ALTER TABLE `t_order` ADD COLUMN `belong_id` bigint NULL COMMENT '所属ID' AFTER `open_id`;

ALTER TABLE `staff` ADD COLUMN `belong_id` bigint NULL COMMENT '所属ID' AFTER `id`;

ALTER TABLE `t_container_logs` ADD COLUMN `belong_id` bigint NULL COMMENT '所属ID' AFTER `action`;

ALTER TABLE `t_payout` ADD COLUMN `belong_id` bigint NULL COMMENT '所属ID' AFTER `pay_time`;

ALTER TABLE `t_payout_person` ADD COLUMN `belong_id` bigint NULL COMMENT '所属ID' AFTER `person_id`;

ALTER TABLE `t_site_audit` ADD COLUMN `belong_id` bigint NULL COMMENT '所属ID' AFTER `audit_id`;

ALTER TABLE `t_site_detail` MODIFY COLUMN `status` int NULL DEFAULT 0 COMMENT '审核状态 0-待审核 1-通过 2-驳回' AFTER `history_agent_id`;