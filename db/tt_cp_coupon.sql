
CREATE TABLE `tt_cp_coupon`  (
  `coupon_id` bigint NOT NULL AUTO_INCREMENT,
  `coupon_tmpl_id` bigint NOT NULL COMMENT '优惠券模板ID',
  `user_id` bigint NOT NULL COMMENT '用户id',
  `nick_name` varchar(255)  NOT NULL COMMENT '用户昵称',
  `coupon_status` int NOT NULL DEFAULT 0 COMMENT '优惠券状态 0 未使用 1 已使用 -1已撤回 -2 已失效',
  `phone` varchar(20)  NOT NULL COMMENT '手机号码',
  `valid_period_s` datetime NOT NULL COMMENT '使用有效开始时间',
  `valid_period_e` datetime NOT NULL COMMENT '使用有效结束时间',
  `del_flag` int NOT NULL DEFAULT 0 COMMENT '删除状态  0-未删除 1-已删除',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255)  NULL DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255)  NULL DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`coupon_id`) USING BTREE,
  INDEX `idx_coupon_tmplid`(`coupon_tmpl_id` ASC) USING BTREE,
  INDEX `idx_coupon_userid`(`user_id` ASC) USING BTREE,
  INDEX `idx_coupon_status`(`coupon_status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 650 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '优惠券' ROW_FORMAT = Dynamic;

CREATE TABLE `tr_cp_coupon_site`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `coupon_tmpl_id` bigint NOT NULL COMMENT '优惠券模板ID',
  `agent_id` bigint NOT NULL COMMENT '代理商id',
  `agent_belong_id` bigint NOT NULL COMMENT '代理商所属id',
  `agent_name` varchar(255)  NOT NULL COMMENT '代理商名称',
  `agent_user_id` bigint NULL DEFAULT NULL COMMENT '代理商用户id',
  `site_id` bigint NOT NULL COMMENT '网点id',
  `site_belong_id` bigint NOT NULL COMMENT '网点所属ID',
  `site_name` varchar(255)  NOT NULL COMMENT '网点名称',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255)  NULL DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255)  NULL DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 102 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '优惠券网点tr' ROW_FORMAT = Dynamic;

CREATE TABLE `tt_cp_coupon_tmpl`  (
  `coupon_tmpl_id` bigint NOT NULL AUTO_INCREMENT COMMENT '优惠券模板ID',
  `coupon_name` varchar(255)  NOT NULL DEFAULT '' COMMENT '优惠券名称',
  `issue_count` int NOT NULL COMMENT '发放总量',
  `received_count` int NOT NULL DEFAULT 0 COMMENT '领取总量',
  `used_count` int NOT NULL DEFAULT 0 COMMENT '使用总量',
  `coupon_type` int NOT NULL COMMENT '优惠券类型 1 平台优惠券 2 新用户优惠券',
  `recall_flag` tinyint(1) NOT NULL DEFAULT 0 COMMENT '是否已撤回',
  `del_flag` int NOT NULL DEFAULT 0 COMMENT '删除状态  0-未删除 1-已删除',
  `receive_time_s` datetime NOT NULL COMMENT '领取开始时间',
  `receive_time_e` datetime NOT NULL COMMENT '领取结束时间',
  `valid_time_type` int NOT NULL COMMENT '用券时间类型：1:固定类型 2:领取当日起',
  `valid_period_s` datetime NULL DEFAULT NULL COMMENT '使用有效开始时间',
  `valid_period_e` datetime NULL DEFAULT NULL COMMENT '使用有效结束时间',
  `valid_days` int NOT NULL DEFAULT 0 COMMENT '几天内可使用',
  `discount_type` int NOT NULL COMMENT '1:立减 2:折扣',
  `discount_value` decimal(16, 4) NOT NULL DEFAULT 0.0000 COMMENT '折扣值',
  `receive_rule_type` int NOT NULL DEFAULT 1 COMMENT '领取规则 1 不限 2 每人限领 3 每人每天限领',
  `every_receive_count` int NULL DEFAULT 0 COMMENT '每人可以领取几张',
  `trigger_type` int NOT NULL COMMENT '推送类型:1 系统弹窗 2 领取触发',
  `trigger_dic_list` json NULL COMMENT '优惠券推送弹窗',
  `explanation` text  NOT NULL COMMENT '优惠券说明',
  `all_site` tinyint(1) NOT NULL DEFAULT 1 COMMENT '是否所有网点 0 false 1 true',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255)  NULL DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255)  NULL DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`coupon_tmpl_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 161 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '优惠券模板' ROW_FORMAT = DYNAMIC;

CREATE TABLE `tl_cp_coupon_record`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL COMMENT '用户id',
  `order_id` bigint NOT NULL COMMENT '订单ID',
  `order_code` varchar(255)  NOT NULL DEFAULT 'BACK' COMMENT '订单流水号',
  `coupon_record_type` varchar(255)  NOT NULL COMMENT '记录类型',
  `coupon_id` bigint NOT NULL COMMENT '优惠券id',
  `coupon_amt` decimal(16, 4) NOT NULL DEFAULT 0.0000 COMMENT '优惠券金额',
  `del_flag` int NOT NULL DEFAULT 0 COMMENT '删除状态  0-未删除 1-已删除',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255)  NULL DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255)  NULL DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 178 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '优惠券日志' ROW_FORMAT = Dynamic;

CREATE TABLE `tl_ct_container_cycle`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `container_id` bigint NOT NULL COMMENT '容器ID',
  `chip_imei` varchar(255)  NOT NULL COMMENT '芯片imei',
  `start_time` datetime NOT NULL COMMENT '开始时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '结束时间',
  `cycle_type` int NOT NULL DEFAULT 1 COMMENT '类型 1 在线 2 离线',
  `del_flag` int NOT NULL DEFAULT 0 COMMENT '删除状态 0-未删除 1-已删除',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255)  NULL DEFAULT NULL COMMENT '创建人名称',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255)  NULL DEFAULT NULL COMMENT '修改人名称',
  `update_time` datetime NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 120 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

CREATE TABLE `tr_cp_coupon_order`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `order_id` bigint NOT NULL COMMENT '订单ID',
  `order_code` varchar(255)  NOT NULL COMMENT '订单流水号',
  `coupon_id` bigint NOT NULL COMMENT '优惠券id',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255)  NULL DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255)  NULL DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `idx_cp_oid_cpid`(`order_id` ASC, `coupon_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 151 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '优惠券订单tr' ROW_FORMAT = Dynamic;