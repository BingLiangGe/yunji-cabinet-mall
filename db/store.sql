ALTER TABLE tt_cp_coupon_tmpl CHANGE all_site site_scope_type int not null default 1;
UPDATE tt_cp_coupon_tmpl SET site_scope_type = 2 WHERE site_scope_type = 0 ;
ALTER TABLE tr_cp_coupon_site ADD  site_scope_type int not null default 2 NOT NULL COMMENT '1 所有网点权限 2 指定网点权限 3 排除网点权限' AFTER site_name;

CREATE TABLE `tl_ct_container_scan`  (
                                         `scan_code` varchar(100)  NOT NULL COMMENT 'id',
                                         `scan_user_id` bigint NOT NULL COMMENT '扫描用户id',
                                         `scan_phone` varchar(64)  NOT NULL COMMENT '手机号码',
                                         `scan_user_name` varchar(255)  NOT NULL COMMENT '昵称',
                                         `container_id` bigint NOT NULL COMMENT '售卖柜id',
                                         `order_times` int NOT NULL DEFAULT 0 COMMENT '下单次数',
                                         `query_product_times` int NOT NULL DEFAULT 0 COMMENT '查看商品次数',
                                         `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
                                         `create_name` varchar(255)  NULL DEFAULT NULL COMMENT '创建人姓名',
                                         `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                         `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
                                         `update_name` varchar(255)  NULL DEFAULT NULL COMMENT '修改人姓名',
                                         `update_time` datetime NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                                         PRIMARY KEY (`scan_code`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;