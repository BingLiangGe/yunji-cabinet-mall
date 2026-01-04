CREATE TABLE `v3_attr_table` (
  `attr_id` bigint NOT NULL AUTO_INCREMENT COMMENT '属性ID',
  `attr_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '属性名',
  `sort` int DEFAULT NULL COMMENT '排序',
  `del_flag` int DEFAULT '0' COMMENT '删除状态  0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改人时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`attr_id`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='商品属性表';


CREATE TABLE `v3_attr_values` (
  `value_id` bigint NOT NULL AUTO_INCREMENT COMMENT '属性值ID',
  `attr_id` bigint DEFAULT NULL COMMENT '属性ID',
  `attr_value` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '属性值名',
  `status` int DEFAULT '0' COMMENT '使用状态 0-启用 1-停用',
  `del_flag` int DEFAULT '0' COMMENT '删除状态  0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`value_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=195 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='商品属性值表';



CREATE TABLE `v3_brand_table` (
  `brand_id` bigint NOT NULL AUTO_INCREMENT COMMENT '品牌ID',
  `brand_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '品牌名称',
  `sort` bigint DEFAULT NULL COMMENT '排序',
  `del_flag` int DEFAULT '0' COMMENT '删除状态  0-未删除  1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改人时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`brand_id`)
) ENGINE=InnoDB AUTO_INCREMENT=112 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='商品品牌表';


CREATE TABLE `v3_product_attr` (
  `bind_id` bigint NOT NULL AUTO_INCREMENT COMMENT '关联ID',
  `product_id` bigint DEFAULT NULL COMMENT '商品ID',
  `attr_id` bigint DEFAULT NULL COMMENT '属性ID',
  `attr_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '属性名',
  `value_id` bigint DEFAULT NULL COMMENT '属性值ID',
  `attr_value` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '属性值',
  `sort` int DEFAULT NULL COMMENT '排序',
  `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`bind_id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='商品属性绑定表';


CREATE TABLE `v3_unit_table` (
  `unit_id` bigint NOT NULL AUTO_INCREMENT COMMENT '单位ID',
  `unit_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '单位名称',
  `sort` int DEFAULT NULL COMMENT '排序',
  `del_flag` int DEFAULT '0' COMMENT '删除状态  0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改人时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`unit_id`)
) ENGINE=InnoDB AUTO_INCREMENT=126 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='商品单位表';


ALTER TABLE `product` ADD COLUMN `brand_id` bigint DEFAULT NULL COMMENT '品牌ID' AFTER `product_type`;
ALTER TABLE `product` ADD COLUMN `unit_id` bigint DEFAULT NULL COMMENT '单位ID' AFTER `brand_id`;


ALTER TABLE `sys_user` ADD COLUMN `belong_id` bigint DEFAULT NULL COMMENT '用户信息ID' AFTER `user_type`;
ALTER TABLE `sys_user` ADD COLUMN `main_account` int DEFAULT NULL COMMENT '是否为组长 0-否 1-是' AFTER `belong_id`;


CREATE TABLE `v3_stock_table` (
  `stock_id` bigint NOT NULL AUTO_INCREMENT COMMENT '库存ID',
  `belong_id` bigint DEFAULT NULL COMMENT '所属单位ID',
  `product_id` bigint DEFAULT NULL COMMENT '商品ID',
  `all_stock` decimal(10,2) DEFAULT '0.00' COMMENT '全部库存',
  `usable_stock` decimal(10,2) DEFAULT '0.00' COMMENT '可用库存',
  `disable_stock` decimal(10,2) DEFAULT '0.00' COMMENT '不可用库存',
  `frozen_stock` decimal(10,2) DEFAULT '0.00' COMMENT '占用库存',
  `warm_value` decimal(10,2) DEFAULT '20.00' COMMENT '预警值',
  `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`stock_id`)
) ENGINE=InnoDB AUTO_INCREMENT=99 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='商品仓库';


CREATE TABLE `v3_storage_records` (
  `record_id` bigint NOT NULL AUTO_INCREMENT COMMENT '记录单ID',
  `belong_id` bigint DEFAULT NULL COMMENT '所属单位ID',
  `ticket_id` bigint DEFAULT NULL COMMENT '出入库单据ID',
  `ticket_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '出入库单据编码',
  `business_id` bigint DEFAULT NULL COMMENT '业务ID',
  `business_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '业务单号',
  `storage_type` int DEFAULT '1' COMMENT '1-入库 2-出库 ',
  `product_id` bigint DEFAULT NULL COMMENT '商品ID',
  `product_sku` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品sku',
  `product_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品名称',
  `unit_id` bigint DEFAULT NULL COMMENT '商品单位ID',
  `unit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品单位名称',
  `expect_quantity` decimal(10,2) DEFAULT '0.00' COMMENT '预计出库量',
  `actual_quantity` decimal(10,2) DEFAULT '0.00' COMMENT '实际出库量',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '出入库备注',
  `operate_time` datetime DEFAULT NULL COMMENT '出入库时间',
  `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`record_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=219 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='出入库记录表';

CREATE TABLE `v3_storage_ticket` (
  `ticket_id` bigint NOT NULL AUTO_INCREMENT COMMENT '单据ID',
  `ticket_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '单据编号',
  `product_type` bigint DEFAULT NULL COMMENT '商品种类',
  `business_id` bigint DEFAULT NULL COMMENT '业务单ID',
  `business_type` int DEFAULT '0' COMMENT '业务单类型  0-无 1-调拨单 2-坏返单 3-维修单 4-盘点单 5-生产单 6-采购单 7-退货单 8-废品单 9-其他 ',
  `business_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '业务单号',
  `storage_status` int DEFAULT '1' COMMENT '1-待出入库 2-已出入库 3-部分出入库 4-已取消',
  `storage_type` int DEFAULT '1' COMMENT '1-入库 2-出库',
  `operate_id` bigint DEFAULT NULL COMMENT '操作人ID',
  `operate_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '操作人姓名',
  `operate_time` datetime DEFAULT NULL COMMENT '出入库时间',
  `operate_status` int DEFAULT '0' COMMENT '操作状态 0-没动作 1-已填写物流 2-已上传附件',
  `belong_id` bigint DEFAULT NULL COMMENT '所属单位ID',
  `album_pics` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '附件（照片）',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '出入库备注',
  `deletable` int DEFAULT '0' COMMENT '平台创建/是否可删除 0-否 1-是',
  `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`ticket_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=222 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='出入库单据';

CREATE TABLE `v3_express` (
  `express_id` bigint NOT NULL AUTO_INCREMENT COMMENT '物流ID',
  `ticket_id` bigint DEFAULT NULL COMMENT '出入库单据ID',
  `ticket_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '出入库单据单号',
  `express_company` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '物流公司',
  `express_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '物流单号',
  `express_amount` decimal(10,4) DEFAULT NULL COMMENT '运费',
  `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`express_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='物流信息表';

CREATE TABLE `v3_allocate_ticket` (
  `allocate_id` bigint NOT NULL AUTO_INCREMENT COMMENT '调拨ID',
  `allocate_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '调拨单号',
  `belong_id` bigint DEFAULT NULL COMMENT '所属单位ID',
  `out_belong_id` bigint DEFAULT NULL COMMENT '调出单位ID',
  `into_belong_id` bigint DEFAULT NULL COMMENT '调入单位ID',
  `allocate_status` int DEFAULT '0' COMMENT '调拨状态 0-草稿 1-待出库 2-待收货 3-已完成 4-已取消 5-作废',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '调拨备注',
  `apply_time` datetime DEFAULT NULL COMMENT '提交时间',
  `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`allocate_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='调拨单据表';

CREATE TABLE `v3_allocate_info` (
  `info_id` bigint NOT NULL AUTO_INCREMENT COMMENT '详情ID',
  `belong_id` bigint DEFAULT NULL COMMENT '所属单位ID',
  `allocate_id` bigint DEFAULT NULL COMMENT '调拨单据ID',
  `allocate_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '调拨单据单号',
  `product_id` bigint DEFAULT NULL COMMENT '商品ID',
  `product_sku` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品sku',
  `product_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品名称',
  `allocate_amount` int DEFAULT NULL COMMENT '调拨数量',
  `unit_id` bigint DEFAULT NULL COMMENT '商品单位ID',
  `unit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品单位名称',
  `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`info_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=130 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='调拨单详情表';

CREATE TABLE `v3_discard_ticket` (
  `discard_id` bigint NOT NULL AUTO_INCREMENT COMMENT '报废单据ID',
  `discard_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '报废单号',
  `repair_id` bigint DEFAULT NULL COMMENT '维修单据ID',
  `repair_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '维修单据单号',
  `belong_id` bigint DEFAULT NULL COMMENT '发起单位',
  `out_belong_id` bigint DEFAULT NULL COMMENT '出库单位',
  `apply_id` bigint DEFAULT NULL COMMENT '申请人ID',
  `apply_belong_id` bigint DEFAULT NULL COMMENT '申请人所属ID',
  `apply_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '申请人姓名',
  `apply_belong_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '申请人所属名称',
  `apply_time` datetime DEFAULT NULL COMMENT '申请时间',
  `audit_id` bigint DEFAULT NULL COMMENT '审核人ID',
  `audit_belong_id` bigint DEFAULT NULL COMMENT '审核人所属ID',
  `audit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '审核人姓名',
  `audit_belong_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '审核人所属名称',
  `audit_time` datetime DEFAULT NULL COMMENT '审核时间',
  `audit_status` int DEFAULT NULL COMMENT '审核状态  0-待审核 1-通过 2-驳回',
  `discard_status` int DEFAULT '0' COMMENT '报废状态 0-草稿 1-已提交 2-已完成 3-已取消 4-作废',
  `album_pics` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '附件（照片）',
  `reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '驳回原因',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '报废备注',
  `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`discard_id`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='报废单据表';

CREATE TABLE `v3_discard_info` (
  `info_id` bigint NOT NULL AUTO_INCREMENT COMMENT '详情ID',
  `belong_id` bigint DEFAULT NULL COMMENT '所属单位ID',
  `discard_id` bigint DEFAULT NULL COMMENT '报废单据ID',
  `discard_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '报废单据单号',
  `product_id` bigint DEFAULT NULL COMMENT '商品ID',
  `product_sku` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品sku',
  `product_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品名称',
  `discard_amount` decimal(10,2) DEFAULT NULL COMMENT '报废数量',
  `unit_id` bigint DEFAULT NULL COMMENT '商品单位ID',
  `unit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品单位名称',
  `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`info_id`)
) ENGINE=InnoDB AUTO_INCREMENT=105 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='报废单详情表';

CREATE TABLE `v3_stocktake_table` (
  `stocktake_id` bigint NOT NULL AUTO_INCREMENT COMMENT '盘点ID',
  `stocktake_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '盘点单号',
  `stocktake_title` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '盘点标题',
  `stocktake_type` int DEFAULT '0' COMMENT '盘点类型 0-日常盘点 1-月度盘点 2-季度盘点 3-年终盘点',
  `stocktake_status` int DEFAULT '0' COMMENT '盘点状态 盘点状态 0-草稿 1-待盘点 2-盘点中 3-盘点结束 4-已完成 5-已取消 6-作废',
  `belong_id` bigint DEFAULT NULL COMMENT '发起单位',
  `product_type` int DEFAULT NULL COMMENT '商品种类',
  `apply_id` bigint DEFAULT NULL COMMENT '申请人ID',
  `apply_belong_id` bigint DEFAULT NULL COMMENT '申请人所属ID',
  `apply_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '申请人姓名',
  `apply_belong_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '申请人所属名称',
  `start_time` datetime DEFAULT NULL COMMENT '盘点开始时间',
  `apply_time` datetime DEFAULT NULL COMMENT '申请时间',
  `audit_id` bigint DEFAULT NULL COMMENT '审核人ID',
  `audit_belong_id` bigint DEFAULT NULL COMMENT '审核人所属ID',
  `audit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '审核人姓名',
  `audit_belong_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '审核人所属姓名',
  `audit_time` datetime DEFAULT NULL COMMENT '审核时间',
  `audit_status` int DEFAULT NULL COMMENT '审核状态 0-待审核 1-通过 2-驳回',
  `commit_time` datetime DEFAULT NULL COMMENT '提交时间',
  `reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '驳回原因',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '盘点备注',
  `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`stocktake_id`)
) ENGINE=InnoDB AUTO_INCREMENT=129 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='盘点表';

CREATE TABLE `v3_stocktake_info` (
  `info_id` bigint NOT NULL AUTO_INCREMENT COMMENT '详情ID',
  `belong_id` bigint DEFAULT NULL COMMENT '所属单位ID',
  `stocktake_id` bigint DEFAULT NULL COMMENT '盘点表ID',
  `stocktake_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '盘点单号',
  `expect_quantity` decimal(10,2) DEFAULT '0.00' COMMENT '账面可用库存',
  `actual_quantity` decimal(10,2) DEFAULT NULL COMMENT '实际可用库存',
  `stocktake_deviate` decimal(10,2) DEFAULT NULL COMMENT '差距数量',
  `stocktake_result` int DEFAULT '0' COMMENT '盘点结果 0-情况相符 1-盘盈 2-盘亏',
  `product_id` bigint DEFAULT NULL COMMENT '商品ID',
  `product_sku` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品sku',
  `product_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品名称',
  `unit_id` bigint DEFAULT NULL COMMENT '商品单位ID',
  `unit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品单位名称',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '备注',
  `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`info_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='盘点单详情表';

CREATE TABLE `v3_shortcut_menu` (
  `shortcut_id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `belong_id` bigint DEFAULT NULL COMMENT '所属单位ID',
  `user_id` bigint DEFAULT NULL COMMENT '用户ID',
  `menu_id` bigint DEFAULT NULL COMMENT '菜单ID',
  `status` int DEFAULT '0' COMMENT '状态 0-停用 1-启用',
  `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`shortcut_id`)
) ENGINE=InnoDB AUTO_INCREMENT=99 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='快捷权限表';

ALTER TABLE `t_order` ADD COLUMN `read_status` bigint DEFAULT '1' COMMENT '客户查看状态 1-可查看 2-不可查看' AFTER `del_flag`;

ALTER TABLE t_refund ADD COLUMN `applicant_type` varchar(2)  DEFAULT '21' COMMENT '00-管理员 11-代理商 12-员工 13-网点 21-客户' AFTER `apply_time`;

CREATE TABLE `v3_repair_ticket` (
  `repair_id` bigint NOT NULL AUTO_INCREMENT COMMENT '维修单据ID',
  `repair_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '维修单据单号',
  `discard_id` bigint DEFAULT NULL COMMENT '报废单据ID',
  `discard_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '报废单据单号',
  `belong_id` bigint DEFAULT NULL COMMENT '发起单位',
  `out_belong_id` bigint DEFAULT NULL COMMENT '调出单位',
  `into_belong_id` bigint DEFAULT NULL COMMENT '调入单位',
  `repair_status` int DEFAULT '0' COMMENT '维修状态 0-草稿 1-已提交 2-待入库 3-已完成 4-已取消 5-作废',
  `album_pics` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '维修照片',
  `apply_id` bigint DEFAULT NULL COMMENT '申请人ID',
  `apply_belong_id` bigint DEFAULT NULL COMMENT '申请人所属ID',
  `apply_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '申请人姓名',
  `apply_belong_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '申请人所属名称',
  `apply_time` datetime DEFAULT NULL COMMENT '申请时间',
  `audit_id` bigint DEFAULT NULL COMMENT '审核人ID',
  `audit_belong_id` bigint DEFAULT NULL COMMENT '审核人所属ID',
  `audit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '审核人姓名',
  `audit_belong_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '审核人所属名称',
  `audit_time` datetime DEFAULT NULL COMMENT '审核时间',
  `audit_status` int DEFAULT NULL COMMENT '审核状态 0-待审核 1-通过 2-驳回',
  `handle_type` int DEFAULT NULL COMMENT '处理类型 1-返厂 2-报废',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '备注',
  `reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '驳回原因',
  `del_flag` int DEFAULT '0' COMMENT '删除原因 0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`repair_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=161 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='维修单据表';

CREATE TABLE `v3_repair_info` (
  `info_id` bigint NOT NULL AUTO_INCREMENT COMMENT '详情ID',
  `belong_id` bigint DEFAULT NULL COMMENT '所属单位ID',
  `repair_id` bigint DEFAULT NULL COMMENT '维修单据ID',
  `repair_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '维修单据单号',
  `product_id` bigint DEFAULT NULL COMMENT '商品ID',
  `product_sku` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品sku',
  `product_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品名称',
  `repair_amount` int DEFAULT NULL COMMENT '维修数量',
  `unit_id` bigint DEFAULT NULL COMMENT '商品单位ID',
  `unit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '商品单位名称',
  `del_flag` int DEFAULT '0' COMMENT '删除状态 0-未删除 1-已删除',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '备注信息',
  `creator` bigint DEFAULT NULL COMMENT '创建人ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人姓名',
  `updater` bigint DEFAULT NULL COMMENT '修改人ID',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '修改人姓名',
  PRIMARY KEY (`info_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=144 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='维修单详情表';

ALTER TABLE `v3_storage_ticket` ADD COLUMN `express_id` bigint DEFAULT NULL COMMENT '物流ID' AFTER `storage_type`;

ALTER TABLE `v3_express` ADD COLUMN `belong_id` bigint DEFAULT NULL COMMENT '所属ID' AFTER `express_id`;
ALTER TABLE `v3_express` DROP COLUMN `ticket_id`;
ALTER TABLE `v3_express` DROP COLUMN `ticket_code`;

ALTER TABLE `v3_storage_ticket` ADD COLUMN `use_status` int DEFAULT '0' COMMENT '使用状态 0-启用 1-停用' AFTER `deletable`;

INSERT INTO `sys_menu` VALUES (2036, '库存管理', 0, 7, 'inventory', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'druid', 'admin', '2024-08-06 10:11:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2038, '库存查询', 2036, 0, 'inventory', 'inventory/query/index', NULL, 1, 1, 'C', '0', '0', '', '#', 'admin', '2024-08-06 14:23:55', 'admin', '2024-09-03 09:30:35', '');
INSERT INTO `sys_menu` VALUES (2039, '入库管理', 2036, 2, 'warehousing', 'inventory/warehousing/index', NULL, 1, 1, 'C', '0', '0', '', '#', 'admin', '2024-08-06 15:47:09', 'admin', '2024-08-08 14:23:58', '');
INSERT INTO `sys_menu` VALUES (2040, '出库管理', 2036, 3, 'outbound', 'inventory/outbound/index', NULL, 1, 1, 'C', '0', '0', '', '#', 'admin', '2024-08-08 11:43:40', 'admin', '2024-08-08 14:24:14', '');
INSERT INTO `sys_menu` VALUES (2041, '库存调拨', 2036, 4, 'transfer', 'inventory/transfer/index', NULL, 1, 1, 'C', '0', '0', NULL, '#', 'admin', '2024-08-08 15:44:46', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2042, '代理收益统计', 1098, 4, 'agentIncome', 'statistics/agent_income/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-08-08 16:54:30', 'admin', '2024-08-08 17:16:57', '');
INSERT INTO `sys_menu` VALUES (2043, '坏返管理', 2036, 5, 'badReturn', 'inventory/badReturn/index', NULL, 1, 1, 'C', '0', '0', NULL, '#', 'admin', '2024-08-08 16:58:11', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2044, '网点销售统计', 1098, 5, 'siteSell', 'statistics/site_sell/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-08-08 17:20:17', 'admin', '2024-08-08 17:20:28', '');
INSERT INTO `sys_menu` VALUES (2045, '网点收益统计', 1098, 6, 'siteIncome', 'statistics/site_income/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-08-08 17:21:12', 'admin', '2024-08-08 17:21:23', '');
INSERT INTO `sys_menu` VALUES (2046, '报废管理', 2036, 6, 'obsolescence', 'inventory/obsolescence/index', NULL, 1, 1, 'C', '0', '0', NULL, '#', 'admin', '2024-08-08 18:24:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2047, '库存盘点', 2036, 7, 'count', 'inventory/count/index', NULL, 1, 1, 'C', '0', '0', NULL, '#', 'admin', '2024-08-08 20:02:36', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2048, '库存流水', 2036, 1, 'flow', 'inventory/flow/index', NULL, 1, 1, 'C', '0', '0', '', '#', 'admin', '2024-08-09 11:39:34', 'admin', '2024-09-03 09:30:29', '');
INSERT INTO `sys_menu` VALUES (2049, '工具栏新增', 2039, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:warehousing:add', '员工查询', 'admin', '2024-08-13 09:47:24', 'admin', '2024-08-13 09:53:21', '');
INSERT INTO `sys_menu` VALUES (2050, '工具栏删除', 2039, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:warehousing:remove', '员工查询', 'admin', '2024-08-13 09:52:07', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2051, '工具栏导出', 2039, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:warehousing:export', '员工查询', 'admin', '2024-08-13 09:52:38', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2052, '行操作上传附件', 2039, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:warehousing:upload', '员工查询', 'admin', '2024-08-13 09:53:07', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2053, '行操作入库', 2039, 5, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:warehousing:in', '员工查询', 'admin', '2024-08-13 09:53:58', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2054, '工具栏新增', 2040, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:outbound:add', '员工查询', 'admin', '2024-08-13 09:56:18', 'admin', '2024-08-13 09:56:48', '');
INSERT INTO `sys_menu` VALUES (2055, '工具栏删除', 2040, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:outbound:remove', '员工查询', 'admin', '2024-08-13 09:57:36', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2056, '工具栏导出', 2040, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:outbound:export', '员工查询', 'admin', '2024-08-13 09:58:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2057, '行操作出库', 2040, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:outbound:out', '员工查询', 'admin', '2024-08-13 09:58:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2058, '行操作填写物流', 2040, 5, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:outbound:fill', '员工查询', 'admin', '2024-08-13 10:00:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2059, '工具栏新增', 2041, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:transfer:add', '员工查询', 'admin', '2024-08-13 10:03:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2060, '工具栏删除', 2041, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:transfer:remove', '员工查询', 'admin', '2024-08-13 10:03:37', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2061, '工具栏导出', 2041, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:transfer:export', '员工查询', 'admin', '2024-08-13 10:04:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2062, '行操作修改', 2041, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:transfer:update', '员工查询', 'admin', '2024-08-13 10:04:24', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2063, '行操作取消', 2041, 5, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:transfer:cancel', '员工查询', 'admin', '2024-08-13 10:04:47', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2064, '工具栏新增', 2043, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:badReturn:add', '员工查询', 'admin', '2024-08-13 10:08:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2065, '工具栏删除', 2043, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:badReturn:remove', '员工查询', 'admin', '2024-08-13 10:08:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2066, '工具栏导出', 2043, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:badReturn:export', '员工查询', 'admin', '2024-08-13 10:09:15', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2067, '行操作审核', 2043, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:badReturn:audit', '员工查询', 'admin', '2024-08-13 10:09:48', 'admin', '2024-08-13 10:18:14', '');
INSERT INTO `sys_menu` VALUES (2068, '工具栏新增', 2046, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:obsolescence:add', '员工查询', 'admin', '2024-08-13 10:20:36', 'admin', '2024-08-13 10:22:18', '');
INSERT INTO `sys_menu` VALUES (2069, '工具栏删除', 2046, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:obsolescence:remove', '员工查询', 'admin', '2024-08-13 10:21:08', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2070, '工具栏导出', 2046, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:obsolescence:export', '员工查询', 'admin', '2024-08-13 10:21:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2071, '行操作审核', 2046, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:obsolescence:audit', '员工查询', 'admin', '2024-08-13 10:22:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2072, '工具栏新增', 2047, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:count:add', '员工查询', 'admin', '2024-08-13 10:26:56', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2073, '工具栏删除', 2047, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:count:remove', '员工查询', 'admin', '2024-08-13 10:27:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2074, '工具栏导出', 2047, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:count:export', '员工查询', 'admin', '2024-08-13 10:27:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2075, '行操作删除', 2047, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:count:delete', '员工查询', 'admin', '2024-08-13 10:28:00', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2076, '行操作审核', 2047, 5, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:count:audit', '员工查询', 'admin', '2024-08-13 10:28:22', 'admin', '2024-09-13 11:07:35', '');
INSERT INTO `sys_menu` VALUES (2077, '行操作录入', 2047, 6, '', NULL, NULL, 1, 0, 'F', '0', '0', 'inventory:count:entry', '员工查询', 'admin', '2024-08-13 10:29:12', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2078, '品牌库', 1095, 4, 'brand', 'container/brand/index.vue', NULL, 1, 1, 'C', '0', '0', '', '#', 'admin', '2024-08-14 17:57:10', 'admin', '2024-08-16 17:59:53', '');
INSERT INTO `sys_menu` VALUES (2079, '单位库', 1095, 5, 'measure', 'container/measure/index.vue', NULL, 1, 1, 'C', '0', '0', '', '#', 'admin', '2024-08-14 18:09:42', 'admin', '2024-08-16 17:59:47', '');
INSERT INTO `sys_menu` VALUES (2080, '属性库', 1095, 6, 'attribute', 'container/attribute/index.vue', NULL, 1, 1, 'C', '0', '0', '', '#', 'admin', '2024-08-14 18:18:40', 'admin', '2024-08-16 18:04:45', '');
INSERT INTO `sys_menu` VALUES (2081, '子账户管理', 0, 10, 'subAccounts', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'tree', 'admin', '2024-08-20 09:41:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2082, '子账户信息', 2081, 1, 'user', 'system/subAccounts/subUser/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-08-20 09:54:50', 'admin', '2024-09-20 14:31:04', '');
INSERT INTO `sys_menu` VALUES (2083, '子账户角色', 2081, 2, 'role', 'system/subAccounts/subRole/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-08-20 10:03:34', 'admin', '2024-09-20 14:31:12', '');
INSERT INTO `sys_menu` VALUES (2084, '新增', 2082, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'system:subUser:add', '#', 'admin', '2024-08-22 16:37:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2085, '修改', 2082, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'system:subUser:edit', '#', 'admin', '2024-08-22 16:37:44', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2086, '删除', 2082, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', 'system:subUser:remove', '#', 'admin', '2024-08-22 16:38:09', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2087, '导出', 2082, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', 'system:subUser:export', '#', 'admin', '2024-08-22 16:38:36', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2088, '重置密码', 2082, 5, '', NULL, NULL, 1, 0, 'F', '0', '0', 'system:subUser:resetPwd', '#', 'admin', '2024-08-22 16:39:12', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2089, '新增', 2083, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'system:subRole:add', '#', 'admin', '2024-08-22 16:53:17', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2090, '修改', 2083, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'system:subRole:edit', '#', 'admin', '2024-08-22 16:53:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2091, '删除', 2083, 3, '', NULL, NULL, 1, 0, 'F', '0', '0', 'system:subRole:remove', '#', 'admin', '2024-08-22 16:53:51', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2092, '导出', 2083, 4, '', NULL, NULL, 1, 0, 'F', '0', '0', 'system:subRole:export', '#', 'admin', '2024-08-22 16:54:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2093, '批量更新商品', 1141, 7, '', NULL, NULL, 1, 0, 'F', '0', '0', 'container:container:product', '#', 'admin', '2024-08-26 16:55:22', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2094, '商品销售统计', 1098, 7, 'productSell', 'statistics/product_sell/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-09-13 10:23:31', 'admin', '2024-09-13 10:24:04', '');
INSERT INTO `sys_menu` VALUES (2095, '直接退款', 1182, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'container:aftersell:refund', '#', 'admin', '2024-09-18 15:38:25', 'admin', '2024-09-18 15:38:36', '');
INSERT INTO `sys_menu` VALUES (2096, '库存开关', 2036, 999, 'switch', 'inventory/switch/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-09-21 15:29:47', 'admin', '2024-09-21 15:42:51', '');
INSERT INTO `sys_menu` VALUES (2097, '销售统计', 1098, 1, 'platformSell', 'statistics/platform_sell/index', NULL, 1, 1, 'C', '0', '0', '', '#', 'admin', '2023-08-14 02:14:21', 'admin', '2024-09-12 14:35:48', '');
INSERT INTO `sys_menu` VALUES (2098, '收益统计', 1098, 2, 'platformIncome', 'statistics/platform_income/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2023-08-14 03:48:34', 'admin', '2024-09-12 14:35:55', '');
INSERT INTO `sys_menu` VALUES (2099, '代理销售统计', 1098, 3, 'agentSell', 'statistics/agent_sell/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2023-08-14 03:49:03', 'admin', '2024-08-08 17:16:47', '');


INSERT INTO `sys_dict_data` VALUES (157, 0, '已出库', '2', 'inventory_out_status', NULL, 'default', 'N', '0', 'admin', '2024-08-17 13:47:23', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (158, 0, '部分出库', '3', 'inventory_out_status', NULL, 'default', 'N', '0', 'admin', '2024-08-17 13:47:35', 'admin', '2024-08-19 17:49:51', NULL);
INSERT INTO `sys_dict_data` VALUES (159, 0, '已取消', '4', 'inventory_out_status', NULL, 'default', 'N', '0', 'admin', '2024-08-17 13:47:46', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (160, 0, '待入库', '1', 'inventory_in_status', NULL, 'default', 'N', '0', 'admin', '2024-08-17 13:49:18', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (161, 0, '已入库', '2', 'inventory_in_status', NULL, 'default', 'N', '0', 'admin', '2024-08-17 13:49:25', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (162, 0, '部分入库', '3', 'inventory_in_status', NULL, 'default', 'N', '0', 'admin', '2024-08-17 13:49:34', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (163, 0, '已取消', '4', 'inventory_in_status', NULL, 'default', 'N', '0', 'admin', '2024-08-17 13:49:41', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (164, 0, '废品出库', '8', 'inventory_outo_bsolescence', NULL, 'default', 'N', '0', 'admin', '2024-08-17 14:07:54', 'admin', '2024-09-05 14:29:35', NULL);
INSERT INTO `sys_dict_data` VALUES (166, 0, '调拨入库', '1', 'inventory_in_obsolescence', NULL, 'default', 'N', '0', 'admin', '2024-08-17 14:32:51', 'admin', '2024-09-05 14:27:13', NULL);
INSERT INTO `sys_dict_data` VALUES (167, 0, '坏返入库', '2', 'inventory_in_obsolescence', NULL, 'default', 'N', '0', 'admin', '2024-08-17 14:33:01', 'admin', '2024-09-05 14:27:19', NULL);
INSERT INTO `sys_dict_data` VALUES (168, 0, '维修入库', '3', 'inventory_in_obsolescence', NULL, 'default', 'N', '0', 'admin', '2024-08-17 14:33:13', 'admin', '2024-09-05 14:27:25', NULL);
INSERT INTO `sys_dict_data` VALUES (169, 0, '盘盈入库', '4', 'inventory_in_obsolescence', NULL, 'default', 'N', '0', 'admin', '2024-08-17 14:33:37', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (170, 0, '生产入库', '5', 'inventory_in_obsolescence', NULL, 'default', 'N', '0', 'admin', '2024-08-17 14:33:49', 'admin', '2024-09-05 14:27:32', NULL);
INSERT INTO `sys_dict_data` VALUES (171, 0, '采购入库', '6', 'inventory_in_obsolescence', NULL, 'default', 'N', '0', 'admin', '2024-08-17 14:33:58', 'admin', '2024-09-05 14:27:38', NULL);
INSERT INTO `sys_dict_data` VALUES (172, 0, '退货入库', '7', 'inventory_in_obsolescence', NULL, 'default', 'N', '0', 'admin', '2024-08-17 14:34:06', 'admin', '2024-09-05 14:27:45', NULL);
INSERT INTO `sys_dict_data` VALUES (173, 0, '废品入库', '8', 'inventory_in_obsolescence', NULL, 'default', 'N', '0', 'admin', '2024-08-17 14:34:16', 'admin', '2024-09-05 14:27:51', NULL);
INSERT INTO `sys_dict_data` VALUES (175, 0, '调拨单', '1', 'inventory_business_type', NULL, 'default', 'N', '0', 'admin', '2024-08-17 15:30:48', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (176, 0, '坏返单', '2', 'inventory_business_type', NULL, 'default', 'N', '0', 'admin', '2024-08-17 15:30:56', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (177, 0, '维修单', '3', 'inventory_business_type', NULL, 'default', 'N', '0', 'admin', '2024-08-17 15:31:16', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (178, 0, '盘点单', '4', 'inventory_business_type', NULL, 'default', 'N', '0', 'admin', '2024-08-17 15:31:32', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (179, 0, '生产单', '5', 'inventory_business_type', NULL, 'default', 'N', '0', 'admin', '2024-08-17 15:31:43', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (180, 0, '采购单', '6', 'inventory_business_type', NULL, 'default', 'N', '0', 'admin', '2024-08-17 15:31:51', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (181, 0, '退货单', '7', 'inventory_business_type', NULL, 'default', 'N', '0', 'admin', '2024-08-17 15:32:01', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (182, 0, '废品单', '8', 'inventory_business_type', NULL, 'default', 'N', '0', 'admin', '2024-08-17 15:32:09', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (183, 0, '草稿', '0', 'inventory_transfer_allocate_status', NULL, 'default', 'N', '0', 'admin', '2024-08-22 09:44:50', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (184, 0, '待出库', '1', 'inventory_transfer_allocate_status', NULL, 'default', 'N', '0', 'admin', '2024-08-22 09:44:58', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (185, 0, '待收货', '2', 'inventory_transfer_allocate_status', NULL, 'default', 'N', '0', 'admin', '2024-08-22 09:45:07', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (186, 0, '已完成', '3', 'inventory_transfer_allocate_status', NULL, 'default', 'N', '0', 'admin', '2024-08-22 09:45:17', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (187, 0, '已取消', '4', 'inventory_transfer_allocate_status', NULL, 'default', 'N', '0', 'admin', '2024-08-22 09:45:25', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (188, 0, '其他出库', '9', 'inventory_outo_bsolescence', NULL, 'default', 'N', '0', 'admin', '2024-08-23 10:22:15', 'admin', '2024-09-05 14:29:40', NULL);
INSERT INTO `sys_dict_data` VALUES (189, 0, '其他入库', '9', 'inventory_in_obsolescence', NULL, 'default', 'N', '0', 'admin', '2024-08-23 10:22:49', 'admin', '2024-09-05 14:27:57', NULL);
INSERT INTO `sys_dict_data` VALUES (190, 0, '作废', '5', 'inventory_transfer_allocate_status', NULL, 'default', 'N', '0', 'admin', '2024-08-23 10:38:52', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (191, 0, '草稿', '0', 'inventory_obsolescence_discard_status', NULL, 'default', 'N', '0', 'admin', '2024-08-27 14:39:54', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (192, 0, '已提交', '1', 'inventory_obsolescence_discard_status', NULL, 'default', 'N', '0', 'admin', '2024-08-27 14:40:03', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (193, 0, '已完成', '2', 'inventory_obsolescence_discard_status', NULL, 'default', 'N', '0', 'admin', '2024-08-27 14:40:10', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (194, 0, '已取消', '3', 'inventory_obsolescence_discard_status', NULL, 'default', 'N', '0', 'admin', '2024-08-27 14:40:18', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (195, 0, '作废', '4', 'inventory_obsolescence_discard_status', NULL, 'default', 'N', '0', 'admin', '2024-08-27 14:40:24', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (196, 0, '待审核', '0', 'inventory_obsolescence_audit_status', NULL, 'default', 'N', '0', 'admin', '2024-08-27 14:41:12', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (197, 0, '通过', '1', 'inventory_obsolescence_audit_status', NULL, 'default', 'N', '0', 'admin', '2024-08-27 14:41:19', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (198, 0, '驳回', '2', 'inventory_obsolescence_audit_status', NULL, 'default', 'N', '0', 'admin', '2024-08-27 14:41:26', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (199, 0, '草稿', '0', 'inventory_badreturn_repair_status', NULL, 'default', 'N', '0', 'admin', '2024-08-29 14:57:08', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (200, 0, '已提交', '1', 'inventory_badreturn_repair_status', NULL, 'default', 'N', '0', 'admin', '2024-08-29 14:57:17', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (201, 0, '待入库', '2', 'inventory_badreturn_repair_status', NULL, 'default', 'N', '0', 'admin', '2024-08-29 14:57:24', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (202, 0, '已完成', '3', 'inventory_badreturn_repair_status', NULL, 'default', 'N', '0', 'admin', '2024-08-29 14:57:32', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (203, 0, '已取消', '4', 'inventory_badreturn_repair_status', NULL, 'default', 'N', '0', 'admin', '2024-08-29 14:57:41', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (204, 0, '作废', '5', 'inventory_badreturn_repair_status', NULL, 'default', 'N', '0', 'admin', '2024-08-29 14:57:48', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (205, 0, '待审核', '0', 'inventory_audit_status', NULL, 'default', 'N', '0', 'admin', '2024-08-29 14:59:37', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (206, 0, '通过', '1', 'inventory_audit_status', NULL, 'default', 'N', '0', 'admin', '2024-08-29 14:59:44', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (207, 0, '驳回', '2', 'inventory_audit_status', NULL, 'default', 'N', '0', 'admin', '2024-08-29 14:59:51', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (208, 0, '返厂', '1', 'inventory_badreturn_processing_state', NULL, 'default', 'N', '0', 'admin', '2024-08-29 15:01:17', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (209, 0, '报废', '2', 'inventory_badreturn_processing_state', NULL, 'default', 'N', '0', 'admin', '2024-08-29 15:01:23', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (210, 0, '账实相符', '0', 'inventory_count_stock_type', NULL, 'default', 'N', '0', 'admin', '2024-08-30 15:19:43', 'admin', '2024-08-31 15:25:02', NULL);
INSERT INTO `sys_dict_data` VALUES (211, 0, '盘盈', '1', 'inventory_count_stock_type', NULL, 'default', 'N', '0', 'admin', '2024-08-30 15:19:57', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (212, 0, '盘亏', '2', 'inventory_count_stock_type', NULL, 'default', 'N', '0', 'admin', '2024-08-30 15:20:03', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (213, 0, '草稿', '0', 'inventory_count_stock_status', NULL, 'default', 'N', '0', 'admin', '2024-08-30 15:25:44', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (214, 0, '待盘点', '1', 'inventory_count_stock_status', NULL, 'default', 'N', '0', 'admin', '2024-08-30 15:25:58', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (215, 0, '盘点中', '2', 'inventory_count_stock_status', NULL, 'default', 'N', '0', 'admin', '2024-08-30 15:26:07', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (216, 0, '盘点结束', '3', 'inventory_count_stock_status', NULL, 'default', 'N', '0', 'admin', '2024-08-30 15:26:15', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (217, 0, '已完成', '4', 'inventory_count_stock_status', NULL, 'default', 'N', '0', 'admin', '2024-08-30 15:26:28', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (218, 0, '已取消', '5', 'inventory_count_stock_status', NULL, 'default', 'N', '0', 'admin', '2024-08-30 15:26:36', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (219, 0, '作废', '6', 'inventory_count_stock_status', NULL, 'default', 'N', '0', 'admin', '2024-08-30 15:26:43', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (220, 0, '日常盘点', '0', 'inventory_stock_type', NULL, 'default', 'N', '0', 'admin', '2024-08-30 15:28:45', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (221, 0, '月度盘点', '1', 'inventory_stock_type', NULL, 'default', 'N', '0', 'admin', '2024-08-30 15:28:56', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (222, 0, '季度盘点', '2', 'inventory_stock_type', NULL, 'default', 'N', '0', 'admin', '2024-08-30 15:29:08', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (223, 0, '年终盘点', '3', 'inventory_stock_type', NULL, 'default', 'N', '0', 'admin', '2024-08-30 15:29:19', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (224, 0, '退货出库', '7', 'inventory_outo_bsolescence', NULL, 'default', 'N', '0', 'admin', '2024-09-05 14:30:22', 'admin', '2024-09-19 19:56:29', NULL);
INSERT INTO `sys_dict_data` VALUES (225, 0, '其他', '9', 'inventory_business_type', NULL, 'default', 'N', '0', 'admin', '2024-09-05 15:05:41', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (226, 0, '已撤回', '3', 'inventory_audit_status', NULL, 'default', 'N', '0', 'admin', '2024-09-13 19:45:13', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (227, 0, '销售出库', '11', 'inventory_outo_bsolescence', NULL, 'default', 'N', '0', 'admin', '2024-09-24 14:44:52', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (228, 0, '补货入库', '12', 'inventory_in_obsolescence', NULL, 'default', 'N', '0', 'admin', '2024-09-24 14:45:29', '', NULL, NULL);

INSERT INTO `sys_dict_type` VALUES (110, '出库状态', 'inventory_out_status', '0', 'admin', '2024-08-17 13:46:46', 'admin', '2024-08-30 16:04:05', '出库管理');
INSERT INTO `sys_dict_type` VALUES (111, '入库状态', 'inventory_in_status', '0', 'admin', '2024-08-17 13:48:33', 'admin', '2024-08-30 16:04:28', '入库管理');
INSERT INTO `sys_dict_type` VALUES (112, '入库业务类型', 'inventory_in_obsolescence', '0', 'admin', '2024-08-17 14:31:55', 'admin', '2024-08-30 16:04:55', '入库管理');
INSERT INTO `sys_dict_type` VALUES (113, '业务单类型', 'inventory_business_type', '0', 'admin', '2024-08-17 15:30:31', 'admin', '2024-08-30 16:05:22', '库存流水');
INSERT INTO `sys_dict_type` VALUES (114, '调拨状态', 'inventory_transfer_allocate_status', '0', 'admin', '2024-08-22 09:44:15', 'admin', '2024-08-30 16:05:51', '库存管理/库存调拨/调拨状态');
INSERT INTO `sys_dict_type` VALUES (115, '报废状态', 'inventory_obsolescence_discard_status', '0', 'admin', '2024-08-27 14:39:16', 'admin', '2024-08-30 16:06:33', '库存管理/报废管理/报废状态');
INSERT INTO `sys_dict_type` VALUES (116, '报废审核', 'inventory_obsolescence_audit_status', '0', 'admin', '2024-08-27 14:40:54', 'admin', '2024-08-30 16:06:59', '报废单审核状态');
INSERT INTO `sys_dict_type` VALUES (117, '坏返状态', 'inventory_badreturn_repair_status', '0', 'admin', '2024-08-29 14:56:19', 'admin', '2024-08-30 16:07:50', '库存管理/坏返管理/坏返单状态');
INSERT INTO `sys_dict_type` VALUES (118, '单据审核状态', 'inventory_audit_status', '0', 'admin', '2024-08-29 14:59:09', 'admin', '2024-08-30 16:09:54', '库存管理/审核状态');
INSERT INTO `sys_dict_type` VALUES (119, '坏返处理类型', 'inventory_badreturn_processing_state', '0', 'admin', '2024-08-29 15:01:06', 'admin', '2024-08-30 16:09:02', '库存管理/坏返管理/处理类型');
INSERT INTO `sys_dict_type` VALUES (120, '盘点结果', 'inventory_count_stock_type', '0', 'admin', '2024-08-30 15:16:20', 'admin', '2024-08-30 15:18:02', NULL);
INSERT INTO `sys_dict_type` VALUES (121, '盘点状态', 'inventory_count_stock_status', '0', 'admin', '2024-08-30 15:25:28', '', NULL, '库存盘点/盘点状态');
INSERT INTO `sys_dict_type` VALUES (122, '盘点类型', 'inventory_stock_type', '0', 'admin', '2024-08-30 15:28:12', 'admin', '2024-08-30 15:28:32', '库存盘点/盘点管理');

INSERT INTO `sys_role_menu` VALUES (2, 2036);
INSERT INTO `sys_role_menu` VALUES (2, 2038);
INSERT INTO `sys_role_menu` VALUES (2, 2039);
INSERT INTO `sys_role_menu` VALUES (2, 2040);
INSERT INTO `sys_role_menu` VALUES (2, 2041);
INSERT INTO `sys_role_menu` VALUES (2, 2042);
INSERT INTO `sys_role_menu` VALUES (2, 2043);
INSERT INTO `sys_role_menu` VALUES (2, 2044);
INSERT INTO `sys_role_menu` VALUES (2, 2045);
INSERT INTO `sys_role_menu` VALUES (2, 2046);
INSERT INTO `sys_role_menu` VALUES (2, 2047);
INSERT INTO `sys_role_menu` VALUES (2, 2048);
INSERT INTO `sys_role_menu` VALUES (2, 2049);
INSERT INTO `sys_role_menu` VALUES (2, 2050);
INSERT INTO `sys_role_menu` VALUES (2, 2052);
INSERT INTO `sys_role_menu` VALUES (2, 2053);
INSERT INTO `sys_role_menu` VALUES (2, 2054);
INSERT INTO `sys_role_menu` VALUES (2, 2055);
INSERT INTO `sys_role_menu` VALUES (2, 2057);
INSERT INTO `sys_role_menu` VALUES (2, 2058);
INSERT INTO `sys_role_menu` VALUES (2, 2059);
INSERT INTO `sys_role_menu` VALUES (2, 2060);
INSERT INTO `sys_role_menu` VALUES (2, 2062);
INSERT INTO `sys_role_menu` VALUES (2, 2063);
INSERT INTO `sys_role_menu` VALUES (2, 2064);
INSERT INTO `sys_role_menu` VALUES (2, 2065);
INSERT INTO `sys_role_menu` VALUES (2, 2067);
INSERT INTO `sys_role_menu` VALUES (2, 2068);
INSERT INTO `sys_role_menu` VALUES (2, 2069);
INSERT INTO `sys_role_menu` VALUES (2, 2071);
INSERT INTO `sys_role_menu` VALUES (2, 2072);
INSERT INTO `sys_role_menu` VALUES (2, 2073);
INSERT INTO `sys_role_menu` VALUES (2, 2075);
INSERT INTO `sys_role_menu` VALUES (2, 2076);
INSERT INTO `sys_role_menu` VALUES (2, 2077);
INSERT INTO `sys_role_menu` VALUES (2, 2078);
INSERT INTO `sys_role_menu` VALUES (2, 2079);
INSERT INTO `sys_role_menu` VALUES (2, 2080);
INSERT INTO `sys_role_menu` VALUES (2, 2081);
INSERT INTO `sys_role_menu` VALUES (2, 2082);
INSERT INTO `sys_role_menu` VALUES (2, 2083);
INSERT INTO `sys_role_menu` VALUES (2, 2084);
INSERT INTO `sys_role_menu` VALUES (2, 2085);
INSERT INTO `sys_role_menu` VALUES (2, 2086);
INSERT INTO `sys_role_menu` VALUES (2, 2087);
INSERT INTO `sys_role_menu` VALUES (2, 2088);
INSERT INTO `sys_role_menu` VALUES (2, 2089);
INSERT INTO `sys_role_menu` VALUES (2, 2090);
INSERT INTO `sys_role_menu` VALUES (2, 2091);
INSERT INTO `sys_role_menu` VALUES (2, 2092);
INSERT INTO `sys_role_menu` VALUES (2, 2093);
INSERT INTO `sys_role_menu` VALUES (2, 2094);
INSERT INTO `sys_role_menu` VALUES (2, 2095);

INSERT INTO `sys_role_menu` VALUES (100, 2036);
INSERT INTO `sys_role_menu` VALUES (100, 2038);
INSERT INTO `sys_role_menu` VALUES (100, 2039);
INSERT INTO `sys_role_menu` VALUES (100, 2040);
INSERT INTO `sys_role_menu` VALUES (100, 2041);
INSERT INTO `sys_role_menu` VALUES (100, 2043);
INSERT INTO `sys_role_menu` VALUES (100, 2044);
INSERT INTO `sys_role_menu` VALUES (100, 2045);
INSERT INTO `sys_role_menu` VALUES (100, 2046);
INSERT INTO `sys_role_menu` VALUES (100, 2047);
INSERT INTO `sys_role_menu` VALUES (100, 2048);
INSERT INTO `sys_role_menu` VALUES (100, 2050);
INSERT INTO `sys_role_menu` VALUES (100, 2052);
INSERT INTO `sys_role_menu` VALUES (100, 2053);
INSERT INTO `sys_role_menu` VALUES (100, 2055);
INSERT INTO `sys_role_menu` VALUES (100, 2057);
INSERT INTO `sys_role_menu` VALUES (100, 2058);
INSERT INTO `sys_role_menu` VALUES (100, 2059);
INSERT INTO `sys_role_menu` VALUES (100, 2060);
INSERT INTO `sys_role_menu` VALUES (100, 2062);
INSERT INTO `sys_role_menu` VALUES (100, 2063);
INSERT INTO `sys_role_menu` VALUES (100, 2064);
INSERT INTO `sys_role_menu` VALUES (100, 2065);
INSERT INTO `sys_role_menu` VALUES (100, 2068);
INSERT INTO `sys_role_menu` VALUES (100, 2069);
INSERT INTO `sys_role_menu` VALUES (100, 2072);
INSERT INTO `sys_role_menu` VALUES (100, 2073);
INSERT INTO `sys_role_menu` VALUES (100, 2075);
INSERT INTO `sys_role_menu` VALUES (100, 2077);
INSERT INTO `sys_role_menu` VALUES (100, 2081);
INSERT INTO `sys_role_menu` VALUES (100, 2082);
INSERT INTO `sys_role_menu` VALUES (100, 2083);
INSERT INTO `sys_role_menu` VALUES (100, 2084);
INSERT INTO `sys_role_menu` VALUES (100, 2085);
INSERT INTO `sys_role_menu` VALUES (100, 2086);
INSERT INTO `sys_role_menu` VALUES (100, 2087);
INSERT INTO `sys_role_menu` VALUES (100, 2088);
INSERT INTO `sys_role_menu` VALUES (100, 2089);
INSERT INTO `sys_role_menu` VALUES (100, 2090);
INSERT INTO `sys_role_menu` VALUES (100, 2091);
INSERT INTO `sys_role_menu` VALUES (100, 2092);
INSERT INTO `sys_role_menu` VALUES (100, 2093);
INSERT INTO `sys_role_menu` VALUES (100, 2094);

INSERT INTO `sys_role_menu` VALUES (103, 2036);
INSERT INTO `sys_role_menu` VALUES (103, 2038);
INSERT INTO `sys_role_menu` VALUES (103, 2039);
INSERT INTO `sys_role_menu` VALUES (103, 2040);
INSERT INTO `sys_role_menu` VALUES (103, 2041);
INSERT INTO `sys_role_menu` VALUES (103, 2043);
INSERT INTO `sys_role_menu` VALUES (103, 2046);
INSERT INTO `sys_role_menu` VALUES (103, 2047);
INSERT INTO `sys_role_menu` VALUES (103, 2048);
INSERT INTO `sys_role_menu` VALUES (103, 2050);
INSERT INTO `sys_role_menu` VALUES (103, 2051);
INSERT INTO `sys_role_menu` VALUES (103, 2052);
INSERT INTO `sys_role_menu` VALUES (103, 2053);
INSERT INTO `sys_role_menu` VALUES (103, 2055);
INSERT INTO `sys_role_menu` VALUES (103, 2056);
INSERT INTO `sys_role_menu` VALUES (103, 2057);
INSERT INTO `sys_role_menu` VALUES (103, 2058);
INSERT INTO `sys_role_menu` VALUES (103, 2059);
INSERT INTO `sys_role_menu` VALUES (103, 2060);
INSERT INTO `sys_role_menu` VALUES (103, 2061);
INSERT INTO `sys_role_menu` VALUES (103, 2062);
INSERT INTO `sys_role_menu` VALUES (103, 2063);
INSERT INTO `sys_role_menu` VALUES (103, 2064);
INSERT INTO `sys_role_menu` VALUES (103, 2065);
INSERT INTO `sys_role_menu` VALUES (103, 2066);
INSERT INTO `sys_role_menu` VALUES (103, 2068);
INSERT INTO `sys_role_menu` VALUES (103, 2069);
INSERT INTO `sys_role_menu` VALUES (103, 2070);
INSERT INTO `sys_role_menu` VALUES (103, 2072);
INSERT INTO `sys_role_menu` VALUES (103, 2073);
INSERT INTO `sys_role_menu` VALUES (103, 2074);
INSERT INTO `sys_role_menu` VALUES (103, 2075);
INSERT INTO `sys_role_menu` VALUES (103, 2077);

INSERT INTO `sys_role_menu` VALUES (105, 2036);
INSERT INTO `sys_role_menu` VALUES (105, 2038);
INSERT INTO `sys_role_menu` VALUES (105, 2039);
INSERT INTO `sys_role_menu` VALUES (105, 2040);
INSERT INTO `sys_role_menu` VALUES (105, 2041);
INSERT INTO `sys_role_menu` VALUES (105, 2043);
INSERT INTO `sys_role_menu` VALUES (105, 2046);
INSERT INTO `sys_role_menu` VALUES (105, 2047);
INSERT INTO `sys_role_menu` VALUES (105, 2048);
INSERT INTO `sys_role_menu` VALUES (105, 2050);
INSERT INTO `sys_role_menu` VALUES (105, 2051);
INSERT INTO `sys_role_menu` VALUES (105, 2052);
INSERT INTO `sys_role_menu` VALUES (105, 2053);
INSERT INTO `sys_role_menu` VALUES (105, 2055);
INSERT INTO `sys_role_menu` VALUES (105, 2056);
INSERT INTO `sys_role_menu` VALUES (105, 2057);
INSERT INTO `sys_role_menu` VALUES (105, 2058);
INSERT INTO `sys_role_menu` VALUES (105, 2059);
INSERT INTO `sys_role_menu` VALUES (105, 2060);
INSERT INTO `sys_role_menu` VALUES (105, 2061);
INSERT INTO `sys_role_menu` VALUES (105, 2062);
INSERT INTO `sys_role_menu` VALUES (105, 2063);
INSERT INTO `sys_role_menu` VALUES (105, 2064);
INSERT INTO `sys_role_menu` VALUES (105, 2065);
INSERT INTO `sys_role_menu` VALUES (105, 2066);
INSERT INTO `sys_role_menu` VALUES (105, 2068);
INSERT INTO `sys_role_menu` VALUES (105, 2069);
INSERT INTO `sys_role_menu` VALUES (105, 2070);
INSERT INTO `sys_role_menu` VALUES (105, 2072);
INSERT INTO `sys_role_menu` VALUES (105, 2073);
INSERT INTO `sys_role_menu` VALUES (105, 2074);
INSERT INTO `sys_role_menu` VALUES (105, 2075);
INSERT INTO `sys_role_menu` VALUES (105, 2077);
INSERT INTO `sys_role_menu` VALUES (105, 2081);
INSERT INTO `sys_role_menu` VALUES (105, 2082);
INSERT INTO `sys_role_menu` VALUES (105, 2083);
INSERT INTO `sys_role_menu` VALUES (105, 2084);
INSERT INTO `sys_role_menu` VALUES (105, 2085);
INSERT INTO `sys_role_menu` VALUES (105, 2086);
INSERT INTO `sys_role_menu` VALUES (105, 2087);
INSERT INTO `sys_role_menu` VALUES (105, 2088);
INSERT INTO `sys_role_menu` VALUES (105, 2089);
INSERT INTO `sys_role_menu` VALUES (105, 2090);
INSERT INTO `sys_role_menu` VALUES (105, 2091);
INSERT INTO `sys_role_menu` VALUES (105, 2092);
INSERT INTO `sys_role_menu` VALUES (105, 2093);
INSERT INTO `sys_role_menu` VALUES (105, 2094);