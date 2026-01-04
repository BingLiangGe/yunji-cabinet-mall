/*
 Navicat Premium Data Transfer

 Source Server         : 127.0.0.1(MYSQL8.0)
 Source Server Type    : MySQL
 Source Server Version : 80034
 Source Host           : 127.0.0.1:3380
 Source Schema         : cabinet_mall

 Target Server Type    : MySQL
 Target Server Version : 80034
 File Encoding         : 65001

 Date: 23/04/2024 19:39:56
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for gen_table
-- ----------------------------
DROP TABLE IF EXISTS `gen_table`;
CREATE TABLE `gen_table`  (
  `table_id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '表名称',
  `table_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '表描述',
  `sub_table_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '关联子表的表名',
  `sub_table_fk_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '子表关联的外键名',
  `class_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '实体类名称',
  `tpl_category` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'crud' COMMENT '使用的模板（crud单表操作 tree树表操作）',
  `tpl_web_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '前端模板类型（element-ui模版 element-plus模版）',
  `package_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成包路径',
  `module_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成模块名',
  `business_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成业务名',
  `function_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成功能名',
  `function_author` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成功能作者',
  `gen_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '生成代码方式（0zip压缩包 1自定义路径）',
  `gen_path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '/' COMMENT '生成路径（不填默认项目路径）',
  `options` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '其它生成选项',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`table_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for gen_table_column
-- ----------------------------
DROP TABLE IF EXISTS `gen_table_column`;
CREATE TABLE `gen_table_column`  (
  `column_id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_id` bigint NULL DEFAULT NULL COMMENT '归属表编号',
  `column_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列名称',
  `column_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列描述',
  `column_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列类型',
  `java_type` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'JAVA类型',
  `java_field` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'JAVA字段名',
  `is_pk` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否主键（1是）',
  `is_increment` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否自增（1是）',
  `is_required` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否必填（1是）',
  `is_insert` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否为插入字段（1是）',
  `is_edit` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否编辑字段（1是）',
  `is_list` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否列表字段（1是）',
  `is_query` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否查询字段（1是）',
  `query_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'EQ' COMMENT '查询方式（等于、不等于、大于、小于、范围）',
  `html_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）',
  `dict_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `sort` int NULL DEFAULT NULL COMMENT '排序',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`column_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 86 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表字段' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------
INSERT INTO `gen_table_column` VALUES (1, 1, 'id', '主键', 'bigint', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-04-11 10:43:26', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (2, 1, 'member_id', '用户ID', 'bigint', 'Long', 'memberId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (3, 1, 'name', '加盟商姓名', 'varchar(30)', 'String', 'name', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (4, 1, 'phone', '手机号码', 'varchar(64)', 'String', 'phone', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (5, 1, 'site_province', '站点省', 'varchar(255)', 'String', 'siteProvince', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (6, 1, 'site_province_id', '站点省ID', 'bigint', 'Long', 'siteProvinceId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (7, 1, 'site_city', '站点市', 'varchar(255)', 'String', 'siteCity', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (8, 1, 'site_city_id', '站点市ID', 'bigint', 'Long', 'siteCityId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (9, 1, 'site_district', '站点区', 'varchar(255)', 'String', 'siteDistrict', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 9, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (10, 1, 'site_district_id', '站点区ID', 'bigint', 'Long', 'siteDistrictId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (11, 1, 'site_address', '站点详细地址', 'varchar(1024)', 'String', 'siteAddress', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 11, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (12, 1, 'alliance_type', '加盟类型（0固定租金1销售分成2免费）', 'char(1)', 'String', 'allianceType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 12, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (13, 1, 'sell_type', '售卖品类', 'varchar(32)', 'String', 'sellType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 13, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (14, 1, 'album_pics', '图片地址JsonArray', 'varchar(1024)', 'String', 'albumPics', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 14, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (15, 1, 'alliance_status', '状态 0-待审核 1-已入驻 2-已驳回', 'char(1)', 'String', 'allianceStatus', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', '', 15, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (16, 1, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '1', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 16, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (17, 1, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 17, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (18, 1, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '1', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 18, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (19, 1, 'check_name', '审核人名称', 'varchar(32)', 'String', 'checkName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 19, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (20, 1, 'check_time', '审核时间', 'datetime', 'Date', 'checkTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 20, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (21, 1, 'enter_time', '入驻时间', 'datetime', 'Date', 'enterTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 21, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (22, 1, 'remark', '备注', 'varchar(255)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', 'input', '', 22, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (23, 1, 'del_flag', '删除状态 0-未删除 1-已删除', 'int', 'Long', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 23, 'admin', '2024-04-11 10:43:27', 'admin', '2024-04-23 09:23:05');
INSERT INTO `gen_table_column` VALUES (24, 2, 'id', '', 'bigint', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-04-11 17:26:48', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (25, 2, 'agent_id', '代理用户ID', 'bigint', 'Long', 'agentId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-04-11 17:26:48', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (26, 2, 'container_limit', '货柜上限', 'int', 'Long', 'containerLimit', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-04-11 17:26:48', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (27, 2, 'cooperate_way', '合作方式 0-代理合作', 'int', 'Long', 'cooperateWay', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-04-11 17:26:48', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (28, 2, 'province_code', '省份代码', 'varchar(18)', 'String', 'provinceCode', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 9, 'admin', '2024-04-11 17:26:48', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (29, 2, 'province_name', '省份名称', 'varchar(20)', 'String', 'provinceName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 10, 'admin', '2024-04-11 17:26:48', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (30, 2, 'city_code', '城市代码', 'varchar(18)', 'String', 'cityCode', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 11, 'admin', '2024-04-11 17:26:48', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (31, 2, 'city_name', '城市名称', 'varchar(20)', 'String', 'cityName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 12, 'admin', '2024-04-11 17:26:48', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (32, 2, 'county_code', '区县代码', 'varchar(18)', 'String', 'countyCode', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 13, 'admin', '2024-04-11 17:26:48', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (33, 2, 'county_name', '区县名称', 'varchar(20)', 'String', 'countyName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 14, 'admin', '2024-04-11 17:26:48', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (34, 2, 'region', '地区信息', 'varchar(255)', 'String', 'region', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 15, 'admin', '2024-04-11 17:26:48', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (35, 2, 'birth_time', '出生时间', 'datetime', 'Date', 'birthTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 16, 'admin', '2024-04-11 17:26:48', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (36, 2, 'address', '详细地址', 'varchar(255)', 'String', 'address', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 17, 'admin', '2024-04-11 17:26:48', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (37, 2, 'del_flag', '删除状态 0-未删除 1-已删除', 'int', 'Long', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 18, 'admin', '2024-04-11 17:26:48', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (38, 2, 'platform_scale', '平台分成比例（%）', 'decimal(10,4)', 'BigDecimal', 'platformScale', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 7, '', '2024-04-11 19:17:40', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (39, 2, 'agent_scale', '代理商分成比例（%）', 'decimal(10,4)', 'BigDecimal', 'agentScale', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 8, '', '2024-04-11 19:17:40', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (40, 2, 'agent_name', '代理商名称', 'varchar(32)', 'String', 'agentName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, '', '2024-04-11 19:28:53', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (41, 2, 'agent_tel', '代理商手机号', 'varchar(32)', 'String', 'agentTel', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 4, '', '2024-04-11 19:28:53', '', '2024-04-11 19:38:28');
INSERT INTO `gen_table_column` VALUES (42, 3, 'payout_id', '提现ID', 'bigint', 'Long', 'payoutId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (43, 3, 'payout_code', '提现流水号', 'varchar(255)', 'String', 'payoutCode', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (44, 3, 'user_id', '申请人ID', 'bigint', 'Long', 'userId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (45, 3, 'user_name', '申请人名称', 'varchar(255)', 'String', 'userName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (46, 3, 'real_name', '真实姓名', 'varchar(255)', 'String', 'realName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (47, 3, 'user_type', '申请人类型(00:管理员;01:测试;11:代理商;12:员工;21:顾客;)', 'varchar(2)', 'String', 'userType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 6, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (48, 3, 'phone', '申请人电话', 'varchar(255)', 'String', 'phone', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (49, 3, 'apply_time', '申请时间', 'datetime', 'Date', 'applyTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 8, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (50, 3, 'apply_status', '申请状态 (1:待审核;2:待转账;3:已驳回;4:提现成功;5:提现失败;6:已关闭)', 'int', 'Long', 'applyStatus', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'radio', '', 9, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (51, 3, 'amount', '申请金额', 'decimal(10,4)', 'BigDecimal', 'amount', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (52, 3, 'channel', '提现渠道 (1、微信支付; 2、阿里支付)', 'int', 'Long', 'channel', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 11, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (53, 3, 'account', '提现账户', 'varchar(255)', 'String', 'account', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 12, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (54, 3, 'auditor', '审核人ID', 'bigint', 'Long', 'auditor', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 13, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (55, 3, 'audit_name', '审核人名称', 'varchar(255)', 'String', 'auditName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 14, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (56, 3, 'audit_time', '审核时间', 'datetime', 'Date', 'auditTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 15, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (57, 3, 'audit_remark', '审核备注', 'text', 'String', 'auditRemark', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 16, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (58, 3, 'closed_time', '关闭时间', 'datetime', 'Date', 'closedTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 17, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (59, 3, 'finish_time', '完成时间', 'datetime', 'Date', 'finishTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 18, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (60, 3, 'del_flag', '删除状态  (0:未删除;1:已删除;)', 'int', 'Long', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 19, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (61, 3, 'remarks', '备注信息', 'text', 'String', 'remarks', '0', '0', '0', '1', '1', '1', NULL, 'EQ', 'textarea', '', 20, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (62, 3, 'creator', '创建人ID', 'bigint', 'Long', 'creator', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 21, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (63, 3, 'create_name', '创建人姓名', 'varchar(255)', 'String', 'createName', '0', '0', '0', '1', NULL, NULL, NULL, 'LIKE', 'input', '', 22, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (64, 3, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 23, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (65, 3, 'updater', '修改人ID', 'bigint', 'Long', 'updater', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 24, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (66, 3, 'update_name', '修改人姓名', 'varchar(255)', 'String', 'updateName', '0', '0', '0', '1', '1', NULL, NULL, 'LIKE', 'input', '', 25, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (67, 3, 'update_time', '修改时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 26, 'admin', '2024-04-23 09:19:58', 'admin', '2024-04-23 09:22:53');
INSERT INTO `gen_table_column` VALUES (68, 4, 'operate_id', '日志主键', 'bigint', 'Long', 'operateId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (69, 4, 'operate_type', '业务类型(0:未知操作;1:货柜操作;2:货柜检查;3:固件版本;4:固件升级;9:心跳信息;)', 'int', 'Long', 'operateType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 2, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (70, 4, 'operate_time', '操作时间', 'datetime', 'Date', 'operateTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 3, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (71, 4, 'operate_param', '请求参数', 'varchar(2000)', 'String', 'operateParam', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 4, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (72, 4, 'operate_status', '操作状态(0:成功;1:失败;)', 'int', 'Long', 'operateStatus', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', '', 5, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (73, 4, 'order_code', '订单流水号', 'varchar(255)', 'String', 'orderCode', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (74, 4, 'qrcode', '二维码', 'varchar(255)', 'String', 'qrcode', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (75, 4, 'chip_sn', '芯片SN', 'varchar(255)', 'String', 'chipSn', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (76, 4, 'chip_imei', '芯片IMEI', 'varchar(255)', 'String', 'chipImei', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 9, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (77, 4, 'user_id', '用户ID', 'varchar(50)', 'String', 'userId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (78, 4, 'user_name', '用户名称', 'varchar(255)', 'String', 'userName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 11, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (79, 4, 'user_type', '用户类别(0:未知用户;1:后台用户;2:用户端用户;3:员工端用户;)', 'varchar(2)', 'String', 'userType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 12, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (80, 4, 'phone', '用户手机号', 'varchar(255)', 'String', 'phone', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 13, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (81, 4, 'title', '模块标题', 'varchar(50)', 'String', 'title', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 14, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (82, 4, 'message_id', '控制唯一id', 'varchar(255)', 'String', 'messageId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 15, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (83, 4, 'error_text', '错误消息', 'varchar(2000)', 'String', 'errorText', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 16, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (84, 4, 'result_text', '返回参数', 'varchar(2000)', 'String', 'resultText', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 17, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');
INSERT INTO `gen_table_column` VALUES (85, 4, 'result_time', '返回时间', 'datetime', 'Date', 'resultTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 18, 'admin', '2024-04-23 17:24:03', 'admin', '2024-04-23 17:26:44');

-- ----------------------------
-- Table structure for member
-- ----------------------------
DROP TABLE IF EXISTS `member`;
CREATE TABLE `member`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `status` int NULL DEFAULT 0 COMMENT '帐号启用状态:0->正常；1->禁用',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '昵称',
  `gender` int NULL DEFAULT 0 COMMENT '性别：0->未知；1->男；2->女',
  `phone` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号码',
  `create_time` datetime NULL DEFAULT NULL COMMENT '注册时间',
  `birthday` date NULL DEFAULT NULL COMMENT '生日',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '头像',
  `unionid` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '确定用户唯一标识',
  `openid` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户端openid',
  `balance` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '余额',
  `earn_amount` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '累计收益',
  `cash_amount` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '提现金额',
  `remain_amount` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '账户余额',
  `frozen_amount` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '冻结金额',
  `age_label` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '年龄标签',
  `constellation_label` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '星座标签',
  `career_label` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '职业标签',
  `social_label` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '社交现状标签',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 46 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of member
-- ----------------------------

-- ----------------------------
-- Table structure for product
-- ----------------------------
DROP TABLE IF EXISTS `product`;
CREATE TABLE `product`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `sku` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '商品sku',
  `publish_status` int NULL DEFAULT 0 COMMENT '上架状态：0->下架；1->上架',
  `product_type` int NULL DEFAULT NULL COMMENT '商品类型',
  `product_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品名称',
  `sub_title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '副标题',
  `sale` int NULL DEFAULT 0 COMMENT '销量',
  `sale_amount` decimal(10, 0) NULL DEFAULT NULL COMMENT '销售额',
  `price` decimal(10, 2) NULL DEFAULT NULL COMMENT '价格',
  `cost_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '成本价',
  `keywords` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '关键词',
  `note` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `album_pics` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '画册图片，连产品图片限制为5张，以逗号分割',
  `detail_html` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '产品详情网页内容',
  `important_attributes` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '重要属性',
  `other_attributes` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '其他属性',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `sort` int NULL DEFAULT 0 COMMENT '排序',
  `discount_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '折扣价',
  `unit_amount` int(10) UNSIGNED ZEROFILL NULL DEFAULT NULL COMMENT '单位(数量)',
  `grant_type` int NULL DEFAULT NULL COMMENT '授权类型 （0-指定代理商 1-全部授权）',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态 0-未删除 1-已删除',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `sku_only`(`sku` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 51 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '商品信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of product
-- ----------------------------

-- ----------------------------
-- Table structure for product_agent
-- ----------------------------
DROP TABLE IF EXISTS `product_agent`;
CREATE TABLE `product_agent`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `product_id` int NULL DEFAULT NULL COMMENT '商品ID',
  `agent_id` int NULL DEFAULT NULL COMMENT '代理商ID',
  `status` int NULL DEFAULT NULL COMMENT '授权状态 0-正常 1-停用',
  `del_flag` int NULL DEFAULT NULL COMMENT '删除状态 0-未删除 1-已删除',
  `product_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品名称',
  `agent_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '代理商名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 69 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '商品代理商绑定表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of product_agent
-- ----------------------------

-- ----------------------------
-- Table structure for product_type
-- ----------------------------
DROP TABLE IF EXISTS `product_type`;
CREATE TABLE `product_type`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '商品类型',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态 0-未删除 1-已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '商品类型表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of product_type
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_blob_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_blob_triggers`;
CREATE TABLE `qrtz_blob_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `blob_data` blob NULL COMMENT '存放持久化Trigger对象',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_blob_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'Blob类型的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_blob_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_calendars
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_calendars`;
CREATE TABLE `qrtz_calendars`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `calendar_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '日历名称',
  `calendar` blob NOT NULL COMMENT '存放持久化calendar对象',
  PRIMARY KEY (`sched_name`, `calendar_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '日历信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_calendars
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_cron_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_cron_triggers`;
CREATE TABLE `qrtz_cron_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `cron_expression` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'cron表达式',
  `time_zone_id` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '时区',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_cron_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'Cron类型的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_cron_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_fired_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_fired_triggers`;
CREATE TABLE `qrtz_fired_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `entry_id` varchar(95) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度器实例id',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `instance_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度器实例名',
  `fired_time` bigint NOT NULL COMMENT '触发的时间',
  `sched_time` bigint NOT NULL COMMENT '定时器制定的时间',
  `priority` int NOT NULL COMMENT '优先级',
  `state` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态',
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '任务名称',
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '任务组名',
  `is_nonconcurrent` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否并发',
  `requests_recovery` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否接受恢复执行',
  PRIMARY KEY (`sched_name`, `entry_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '已触发的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_fired_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_job_details
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_job_details`;
CREATE TABLE `qrtz_job_details`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '任务名称',
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '任务组名',
  `description` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '相关介绍',
  `job_class_name` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '执行任务类名称',
  `is_durable` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '是否持久化',
  `is_nonconcurrent` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '是否并发',
  `is_update_data` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '是否更新数据',
  `requests_recovery` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '是否接受恢复执行',
  `job_data` blob NULL COMMENT '存放持久化job对象',
  PRIMARY KEY (`sched_name`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '任务详细信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_job_details
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_locks
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_locks`;
CREATE TABLE `qrtz_locks`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `lock_name` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '悲观锁名称',
  PRIMARY KEY (`sched_name`, `lock_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '存储的悲观锁信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_locks
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_paused_trigger_grps
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_paused_trigger_grps`;
CREATE TABLE `qrtz_paused_trigger_grps`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  PRIMARY KEY (`sched_name`, `trigger_group`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '暂停的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_paused_trigger_grps
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_scheduler_state
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_scheduler_state`;
CREATE TABLE `qrtz_scheduler_state`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `instance_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '实例名称',
  `last_checkin_time` bigint NOT NULL COMMENT '上次检查时间',
  `checkin_interval` bigint NOT NULL COMMENT '检查间隔时间',
  PRIMARY KEY (`sched_name`, `instance_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '调度器状态表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_scheduler_state
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_simple_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_simple_triggers`;
CREATE TABLE `qrtz_simple_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `repeat_count` bigint NOT NULL COMMENT '重复的次数统计',
  `repeat_interval` bigint NOT NULL COMMENT '重复的间隔时间',
  `times_triggered` bigint NOT NULL COMMENT '已经触发的次数',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_simple_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '简单触发器的信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_simple_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_simprop_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_simprop_triggers`;
CREATE TABLE `qrtz_simprop_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `str_prop_1` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第一个参数',
  `str_prop_2` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第二个参数',
  `str_prop_3` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第三个参数',
  `int_prop_1` int NULL DEFAULT NULL COMMENT 'int类型的trigger的第一个参数',
  `int_prop_2` int NULL DEFAULT NULL COMMENT 'int类型的trigger的第二个参数',
  `long_prop_1` bigint NULL DEFAULT NULL COMMENT 'long类型的trigger的第一个参数',
  `long_prop_2` bigint NULL DEFAULT NULL COMMENT 'long类型的trigger的第二个参数',
  `dec_prop_1` decimal(13, 4) NULL DEFAULT NULL COMMENT 'decimal类型的trigger的第一个参数',
  `dec_prop_2` decimal(13, 4) NULL DEFAULT NULL COMMENT 'decimal类型的trigger的第二个参数',
  `bool_prop_1` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Boolean类型的trigger的第一个参数',
  `bool_prop_2` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Boolean类型的trigger的第二个参数',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_simprop_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '同步机制的行锁表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_simprop_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_triggers`;
CREATE TABLE `qrtz_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '触发器的名字',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '触发器所属组的名字',
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_job_details表job_name的外键',
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_job_details表job_group的外键',
  `description` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '相关介绍',
  `next_fire_time` bigint NULL DEFAULT NULL COMMENT '上一次触发时间（毫秒）',
  `prev_fire_time` bigint NULL DEFAULT NULL COMMENT '下一次触发时间（默认为-1表示不触发）',
  `priority` int NULL DEFAULT NULL COMMENT '优先级',
  `trigger_state` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '触发器状态',
  `trigger_type` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '触发器的类型',
  `start_time` bigint NOT NULL COMMENT '开始时间',
  `end_time` bigint NULL DEFAULT NULL COMMENT '结束时间',
  `calendar_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '日程表名称',
  `misfire_instr` smallint NULL DEFAULT NULL COMMENT '补偿执行的策略',
  `job_data` blob NULL COMMENT '存放持久化job对象',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  INDEX `sched_name`(`sched_name` ASC, `job_name` ASC, `job_group` ASC) USING BTREE,
  CONSTRAINT `qrtz_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `job_name`, `job_group`) REFERENCES `qrtz_job_details` (`sched_name`, `job_name`, `job_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '触发器详细信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for s_agent_user
-- ----------------------------
DROP TABLE IF EXISTS `s_agent_user`;
CREATE TABLE `s_agent_user`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `agent_id` bigint NULL DEFAULT NULL COMMENT '代理用户ID',
  `agent_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '代理商名称',
  `agent_tel` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '代理商手机号',
  `container_limit` int NULL DEFAULT 100 COMMENT '货柜上限',
  `cooperate_way` int NULL DEFAULT NULL COMMENT '合作方式 0-代理合作',
  `platform_scale` decimal(10, 4) NULL DEFAULT NULL COMMENT '平台分成比例（%）',
  `agent_scale` decimal(10, 4) NULL DEFAULT NULL COMMENT '代理商分成比例（%）',
  `province_code` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省份代码',
  `province_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省份名称',
  `city_code` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '城市代码',
  `city_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '城市名称',
  `county_code` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区县代码',
  `county_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区县名称',
  `region` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '地区信息',
  `birth_time` datetime NULL DEFAULT NULL COMMENT '出生时间',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '详细地址',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态 0-未删除 1-已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 457 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代理用户信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of s_agent_user
-- ----------------------------

-- ----------------------------
-- Table structure for s_alliance
-- ----------------------------
DROP TABLE IF EXISTS `s_alliance`;
CREATE TABLE `s_alliance`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `member_id` bigint NULL DEFAULT NULL COMMENT '用户ID',
  `name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '加盟商姓名',
  `phone` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号码',
  `site_province` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '站点省',
  `site_province_id` bigint NULL DEFAULT NULL COMMENT '站点省ID',
  `site_city` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '站点市',
  `site_city_id` bigint NULL DEFAULT NULL COMMENT '站点市ID',
  `site_district` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '站点区',
  `site_district_id` bigint NULL DEFAULT NULL COMMENT '站点区ID',
  `site_address` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '站点详细地址',
  `alliance_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '加盟类型（0固定租金1销售分成2免费）',
  `sell_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '售卖品类',
  `album_pics` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片地址JsonArray',
  `alliance_status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '状态 0-待审核 1-已入驻 2-已驳回',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `check_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核人名称',
  `check_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `enter_time` datetime NULL DEFAULT NULL COMMENT '入驻时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态 0-未删除 1-已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 26 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '加盟表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of s_alliance
-- ----------------------------

-- ----------------------------
-- Table structure for staff
-- ----------------------------
DROP TABLE IF EXISTS `staff`;
CREATE TABLE `staff`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `staff_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '员工编号',
  `staff_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '员工昵称/真实姓名',
  `staff_pwd` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '员工密码',
  `sex` int NULL DEFAULT NULL COMMENT '员工性别（0-男 1-女）',
  `age` int NULL DEFAULT NULL COMMENT '年龄',
  `salt` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'salt',
  `staff_tel` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '员工电话',
  `status` int NOT NULL DEFAULT 1 COMMENT '员工状态：0删除(禁用，离职)，1显示（启用，在职）',
  `balance` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '余额',
  `scale_type` int NULL DEFAULT NULL COMMENT '分成类型 0-不分成 1-按交易金额 2-按交易笔数',
  `scale` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '分成比例/每笔金额',
  `agent_id` bigint NULL DEFAULT NULL COMMENT '代理商ID',
  `agent_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '代理商名称',
  `earn_amount` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '累计收益',
  `cash_amount` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '提现金额',
  `remain_amount` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '账户余额',
  `frozen_amount` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '冻结金额',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态 0-未删除 1-已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 472 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '员工表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of staff
-- ----------------------------
INSERT INTO `staff` VALUES (443, 'gc-test', '工厂测试专用', '$2a$10$pdKBe4gPFEQAIpQGlOen4OHa8D9c4FOdpyuFCe9IfoV1XgHLyWnFi', NULL, NULL, '$2a$10$pdKBe4gPFEQAIpQGlOen4O', '13145876644', 1, 0.0000, NULL, 0.0000, NULL, NULL, 0.0000, 0.0000, 0.0000, 0.0000, '2024-03-12 00:00:00', 0);

-- ----------------------------
-- Table structure for staff_notice
-- ----------------------------
DROP TABLE IF EXISTS `staff_notice`;
CREATE TABLE `staff_notice`  (
  `message_id` bigint NOT NULL AUTO_INCREMENT COMMENT '员工消息ID',
  `staff_id` bigint NULL DEFAULT NULL COMMENT '员工ID',
  `notice_id` bigint NULL DEFAULT NULL COMMENT '通知ID',
  `site_id` bigint NULL DEFAULT NULL COMMENT '站点ID',
  `agent_id` bigint NULL DEFAULT NULL COMMENT '代理ID',
  `message_type` int NULL DEFAULT NULL COMMENT '消息类型',
  `read_status` int NULL DEFAULT 0 COMMENT '阅读状态 0-未读 1-已读',
  `read_time` datetime NULL DEFAULT NULL COMMENT '阅读时间',
  `status` int NULL DEFAULT 0 COMMENT '状态(0 正常 1 删除)',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人名称',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人名称',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`message_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 79 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of staff_notice
-- ----------------------------

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `config_id` int NOT NULL AUTO_INCREMENT COMMENT '参数主键',
  `config_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '参数名称',
  `config_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '参数键名',
  `config_value` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '参数键值',
  `config_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`config_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '参数配置表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2024-04-01 19:57:25', '', NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config` VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2024-04-01 19:57:25', '', NULL, '初始化密码 123456');
INSERT INTO `sys_config` VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-dark', 'Y', 'admin', '2024-04-01 19:57:25', '', NULL, '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config` VALUES (4, '账号自助-验证码开关', 'sys.account.captchaEnabled', 'false', 'Y', 'admin', '2024-04-01 19:57:25', 'admin', '2024-04-10 16:45:53', '是否开启验证码功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 'admin', '2024-04-01 19:57:25', '', NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (6, '用户登录-黑名单列表', 'sys.login.blackIPList', '', 'Y', 'admin', '2024-04-01 19:57:25', '', NULL, '设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）');

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_dept`;
CREATE TABLE `sys_dept`  (
  `dept_id` bigint NOT NULL AUTO_INCREMENT COMMENT '部门id',
  `parent_id` bigint NULL DEFAULT 0 COMMENT '父部门id',
  `ancestors` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '祖级列表',
  `dept_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '部门名称',
  `order_num` int NULL DEFAULT 0 COMMENT '显示顺序',
  `leader` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '负责人',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '部门状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`dept_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '部门表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept` VALUES (100, 0, '0', '深圳市云集互联生态科技有限公司', 0, '云集互联', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-04-01 19:57:25', '', NULL);
INSERT INTO `sys_dept` VALUES (101, 100, '0,100', '深圳总公司', 1, '云集互联', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-04-01 19:57:25', '', NULL);
INSERT INTO `sys_dept` VALUES (102, 100, '0,100', '长沙分公司', 2, '云集互联', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-04-01 19:57:25', '', NULL);
INSERT INTO `sys_dept` VALUES (103, 101, '0,100,101', '研发部门', 1, '云集互联', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-04-01 19:57:25', '', NULL);
INSERT INTO `sys_dept` VALUES (104, 101, '0,100,101', '市场部门', 2, '云集互联', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-04-01 19:57:25', '', NULL);
INSERT INTO `sys_dept` VALUES (105, 101, '0,100,101', '测试部门', 3, '云集互联', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-04-01 19:57:25', '', NULL);
INSERT INTO `sys_dept` VALUES (106, 101, '0,100,101', '财务部门', 4, '云集互联', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-04-01 19:57:25', '', NULL);
INSERT INTO `sys_dept` VALUES (107, 101, '0,100,101', '运维部门', 5, '云集互联', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-04-01 19:57:25', '', NULL);
INSERT INTO `sys_dept` VALUES (108, 102, '0,100,102', '市场部门', 1, '云集互联', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-04-01 19:57:25', '', NULL);
INSERT INTO `sys_dept` VALUES (109, 102, '0,100,102', '财务部门', 2, '云集互联', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-04-01 19:57:25', '', NULL);

-- ----------------------------
-- Table structure for sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_data`;
CREATE TABLE `sys_dict_data`  (
  `dict_code` bigint NOT NULL AUTO_INCREMENT COMMENT '字典编码',
  `dict_sort` int NULL DEFAULT 0 COMMENT '字典排序',
  `dict_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典标签',
  `dict_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典键值',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `css_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '样式属性（其他样式扩展）',
  `list_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '表格回显样式',
  `is_default` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'N' COMMENT '是否默认（Y是 N否）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 124 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典数据表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data` VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '性别男');
INSERT INTO `sys_dict_data` VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '性别女');
INSERT INTO `sys_dict_data` VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '性别未知');
INSERT INTO `sys_dict_data` VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '显示菜单');
INSERT INTO `sys_dict_data` VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '隐藏菜单');
INSERT INTO `sys_dict_data` VALUES (6, 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (7, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (8, 1, '正常', '0', 'sys_job_status', '', 'primary', 'Y', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (9, 2, '暂停', '1', 'sys_job_status', '', 'danger', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (10, 1, '默认', 'DEFAULT', 'sys_job_group', '', '', 'Y', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '默认分组');
INSERT INTO `sys_dict_data` VALUES (11, 2, '系统', 'SYSTEM', 'sys_job_group', '', '', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '系统分组');
INSERT INTO `sys_dict_data` VALUES (12, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '系统默认是');
INSERT INTO `sys_dict_data` VALUES (13, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '系统默认否');
INSERT INTO `sys_dict_data` VALUES (14, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '通知');
INSERT INTO `sys_dict_data` VALUES (15, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '公告');
INSERT INTO `sys_dict_data` VALUES (16, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (17, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '关闭状态');
INSERT INTO `sys_dict_data` VALUES (18, 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '其他操作');
INSERT INTO `sys_dict_data` VALUES (19, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '新增操作');
INSERT INTO `sys_dict_data` VALUES (20, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '修改操作');
INSERT INTO `sys_dict_data` VALUES (21, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '删除操作');
INSERT INTO `sys_dict_data` VALUES (22, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '授权操作');
INSERT INTO `sys_dict_data` VALUES (23, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '导出操作');
INSERT INTO `sys_dict_data` VALUES (24, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '导入操作');
INSERT INTO `sys_dict_data` VALUES (25, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '强退操作');
INSERT INTO `sys_dict_data` VALUES (26, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '生成操作');
INSERT INTO `sys_dict_data` VALUES (27, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '清空操作');
INSERT INTO `sys_dict_data` VALUES (28, 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (29, 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (30, 0, '顶部栏区域', '0', 'home_type', NULL, 'default', 'N', '0', 'admin', '2023-05-11 14:02:57', 'admin', '2023-07-14 09:45:03', '顶部栏区域');
INSERT INTO `sys_dict_data` VALUES (31, 1, '首页banner区域', '1', 'home_type', NULL, 'default', 'N', '0', 'admin', '2023-05-11 14:03:20', 'admin', '2023-07-14 09:46:10', '首页banner区域');
INSERT INTO `sys_dict_data` VALUES (32, 3, '操作指南区域', '3', 'home_type', NULL, 'default', 'N', '0', 'admin', '2023-05-11 14:13:05', 'admin', '2023-07-14 09:47:04', '操作指南区域');
INSERT INTO `sys_dict_data` VALUES (33, 4, '热门推荐区域', '4', 'home_type', NULL, 'default', 'N', '0', 'admin', '2023-05-11 14:13:19', 'admin', '2023-07-14 09:47:21', '热门推荐区域');
INSERT INTO `sys_dict_data` VALUES (34, 6, '精彩推荐区域', '6', 'home_type', NULL, 'default', 'N', '0', 'admin', '2023-05-11 14:13:46', 'admin', '2023-07-14 09:47:36', '精彩推荐区域');
INSERT INTO `sys_dict_data` VALUES (35, 2, '首页Banner下方区域', '2', 'home_type', NULL, 'default', 'N', '0', 'admin', '2023-05-17 20:19:48', 'admin', '2023-07-14 09:46:31', NULL);
INSERT INTO `sys_dict_data` VALUES (36, 7, '操作指南广告', '7', 'home_type', NULL, 'default', 'N', '0', 'admin', '2023-05-17 20:19:57', 'admin', '2023-07-14 09:50:06', NULL);
INSERT INTO `sys_dict_data` VALUES (37, 8, '支付后广告', '8', 'home_type', NULL, 'default', 'N', '0', 'admin', '2023-05-17 20:20:09', 'admin', '2023-07-14 09:45:49', NULL);
INSERT INTO `sys_dict_data` VALUES (38, 0, '上架', '1', 'publish_status', NULL, 'success', 'N', '0', 'admin', '2023-05-19 15:47:57', 'admin', '2024-04-03 10:38:51', NULL);
INSERT INTO `sys_dict_data` VALUES (39, 0, '下架', '0', 'publish_status', NULL, 'danger', 'N', '0', 'admin', '2023-05-19 15:48:04', 'admin', '2024-04-03 10:38:57', NULL);
INSERT INTO `sys_dict_data` VALUES (45, 21, '用户协议', '21', 'home_type', NULL, 'default', 'N', '0', 'admin', '2023-05-20 01:17:57', 'admin', '2023-07-14 09:45:44', NULL);
INSERT INTO `sys_dict_data` VALUES (46, 22, '隐私政策', '22', 'home_type', NULL, 'default', 'N', '0', 'admin', '2023-05-20 01:18:13', 'admin', '2023-07-14 09:45:41', NULL);
INSERT INTO `sys_dict_data` VALUES (47, 23, '客服电话', '23', 'home_type', NULL, 'default', 'N', '0', 'admin', '2023-05-20 01:18:23', 'admin', '2023-07-14 09:45:38', NULL);
INSERT INTO `sys_dict_data` VALUES (48, 24, '公司简介', '24', 'home_type', NULL, 'default', 'N', '0', 'admin', '2023-05-20 01:18:35', 'admin', '2023-07-14 09:45:34', NULL);
INSERT INTO `sys_dict_data` VALUES (49, 25, '发展历程', '25', 'home_type', NULL, 'default', 'N', '0', 'admin', '2023-05-20 01:18:44', 'admin', '2023-07-14 09:45:52', NULL);
INSERT INTO `sys_dict_data` VALUES (50, 0, '离线', '0', 'container_activation_status', NULL, 'warning', 'N', '0', 'admin', '2023-05-31 04:52:39', 'admin', '2023-09-23 12:47:42', NULL);
INSERT INTO `sys_dict_data` VALUES (51, 0, '在线', '1', 'container_activation_status', NULL, 'primary', 'N', '0', 'admin', '2023-05-31 04:52:44', 'admin', '2023-09-23 12:47:32', NULL);
INSERT INTO `sys_dict_data` VALUES (52, 0, '通用柜', '0', 'container_type', NULL, 'default', 'N', '0', 'admin', '2023-05-31 04:53:24', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (53, 0, '冷藏柜', '1', 'container_type', NULL, 'default', 'N', '0', 'admin', '2023-05-31 04:53:31', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (54, 0, '取餐柜', '2', 'container_type', NULL, 'default', 'N', '0', 'admin', '2023-05-31 04:53:40', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (55, 0, '快递柜', '3', 'container_type', NULL, 'default', 'N', '0', 'admin', '2023-05-31 04:53:50', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (56, 0, '六角形', '0', 'container_appearance', NULL, 'default', 'N', '0', 'admin', '2023-05-31 04:55:47', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (57, 0, '正方形', '1', 'container_appearance', NULL, 'default', 'N', '0', 'admin', '2023-05-31 04:55:52', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (58, 0, '长方形', '2', 'container_appearance', NULL, 'default', 'N', '0', 'admin', '2023-05-31 04:56:00', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (59, 0, '其他形状', '3', 'container_appearance', NULL, 'default', 'N', '0', 'admin', '2023-05-31 04:56:14', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (60, 0, '内部富文本', '0', 'home_jump_type', NULL, 'default', 'N', '0', 'admin', '2023-07-12 23:00:53', '', NULL, '0内链，1外链，2小程序');
INSERT INTO `sys_dict_data` VALUES (61, 0, '外链', '1', 'home_jump_type', NULL, 'default', 'N', '0', 'admin', '2023-07-12 23:01:01', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (62, 0, '小程序', '2', 'home_jump_type', NULL, 'default', 'N', '0', 'admin', '2023-07-12 23:01:06', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (63, 5, '精彩推荐上方区域', '5', 'home_type', NULL, 'default', 'N', '0', 'admin', '2023-07-14 09:39:35', 'admin', '2023-07-14 09:47:26', '精彩推荐上方区域');
INSERT INTO `sys_dict_data` VALUES (64, 0, '固定租金', '0', 'alliance_type', NULL, 'default', 'N', '0', 'admin', '2023-07-22 00:16:22', '', NULL, '0固定租金1销售分成2免费）');
INSERT INTO `sys_dict_data` VALUES (65, 0, '销售分成', '1', 'alliance_type', NULL, 'default', 'N', '0', 'admin', '2023-07-22 00:16:34', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (66, 0, '免费', '2', 'alliance_type', NULL, 'default', 'N', '0', 'admin', '2023-07-22 00:16:40', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (67, 0, '零售', '0', 'sell_type', NULL, 'default', 'N', '0', 'admin', '2023-07-22 00:17:21', '', NULL, '（0零售1其他）');
INSERT INTO `sys_dict_data` VALUES (68, 0, '其他', '1', 'sell_type', NULL, 'default', 'N', '0', 'admin', '2023-07-22 00:17:26', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (69, 0, '已发起', '0', 'alliance_status', NULL, 'default', 'N', '0', 'admin', '2023-07-22 00:17:54', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (70, 0, '不显示', '0', 'is_show', NULL, 'default', 'N', '0', 'admin', '2023-08-11 16:23:17', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (71, 0, '显示', '1', 'is_show', NULL, 'default', 'N', '0', 'admin', '2023-08-11 16:23:23', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (72, 0, '酒店类网点', '0', 'site_type', NULL, 'default', 'N', '0', 'admin', '2023-10-24 11:20:15', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (73, 0, '网吧类网点', '1', 'site_type', NULL, 'default', 'N', '0', 'admin', '2023-10-24 11:20:22', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (75, 0, '待支付', '0', 'order_status', 'text-info text-bold', 'default', 'N', '0', 'admin', '2023-10-27 17:22:46', 'admin', '2024-04-16 14:19:54', NULL);
INSERT INTO `sys_dict_data` VALUES (76, 0, '支付成功', '1', 'order_status', 'text-success text-bold', 'default', 'N', '0', 'admin', '2023-10-27 17:22:52', 'admin', '2024-04-16 14:19:58', NULL);
INSERT INTO `sys_dict_data` VALUES (77, 0, '已完成', '2', 'order_status', ' text-over text-bold', 'default', 'N', '0', 'admin', '2023-10-27 17:22:58', 'admin', '2024-04-16 16:57:06', NULL);
INSERT INTO `sys_dict_data` VALUES (78, 0, '申请退款', '3', 'order_status', 'text-warning text-bold', 'default', 'N', '0', 'admin', '2023-10-27 17:23:08', 'admin', '2024-04-18 21:10:18', NULL);
INSERT INTO `sys_dict_data` VALUES (79, 0, '退款中', '4', 'order_status', 'text-danger text-bold', 'default', 'N', '0', 'admin', '2023-10-27 17:23:14', 'admin', '2024-04-17 09:07:50', NULL);
INSERT INTO `sys_dict_data` VALUES (80, 0, '已退款', '5', 'order_status', NULL, 'default', 'N', '0', 'admin', '2023-10-27 17:23:20', 'admin', '2024-04-17 09:06:28', NULL);
INSERT INTO `sys_dict_data` VALUES (81, 0, '有货', '1', 'container_product_status', NULL, 'success', 'N', '0', 'admin', '2023-11-21 01:18:30', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (82, 0, '无货', '0', 'container_product_status', NULL, 'danger', 'N', '0', 'admin', '2023-11-21 01:18:42', 'admin', '2023-11-21 01:18:56', NULL);
INSERT INTO `sys_dict_data` VALUES (100, 3, '门店类网点', '2', 'site_type', NULL, 'default', 'N', '0', 'admin', '2024-04-03 14:57:25', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (101, 0, '不分成', '0', 'staff_scale', NULL, 'default', 'N', '0', 'admin', '2024-04-08 11:43:31', 'admin', '2024-04-08 11:43:46', NULL);
INSERT INTO `sys_dict_data` VALUES (102, 0, '按交易金额', '1', 'staff_scale', NULL, 'default', 'N', '0', 'admin', '2024-04-08 11:44:21', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (103, 0, '按交易笔数', '2', 'staff_scale', NULL, 'default', 'N', '0', 'admin', '2024-04-08 11:44:37', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (104, 0, '代理合作', '0', 'cooperate_way', NULL, 'default', 'N', '0', 'admin', '2024-04-12 09:18:26', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (105, 2, '支付失败', '6', 'order_status', 'text-muted text-bold', 'default', 'N', '0', 'admin', '2024-04-14 14:23:33', 'admin', '2024-04-17 09:07:31', NULL);
INSERT INTO `sys_dict_data` VALUES (107, 0, '余额支付', '0', 'pay_mode', NULL, 'default', 'N', '0', 'admin', '2024-04-14 14:37:55', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (108, 1, '微信支付', '1', 'pay_mode', NULL, 'default', 'N', '0', 'admin', '2024-04-14 14:38:06', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (109, 2, '支付宝', '2', 'pay_mode', NULL, 'default', 'N', '0', 'admin', '2024-04-14 14:38:21', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (110, 3, '已关闭', '7', 'order_status', 'text-muted text-bold', 'default', 'N', '0', 'admin', '2024-04-17 09:07:02', 'admin', '2024-04-18 17:04:26', NULL);
INSERT INTO `sys_dict_data` VALUES (111, 0, '已驳回', '2', 'aftersell_status', NULL, 'default', 'N', '0', 'admin', '2024-04-18 21:23:08', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (112, 0, '申请退款', '3', 'aftersell_status', 'text-warning text-bold', 'default', 'N', '0', 'admin', '2024-04-18 21:23:28', 'admin', '2024-04-18 21:29:36', NULL);
INSERT INTO `sys_dict_data` VALUES (113, 0, '退款中', '4', 'aftersell_status', 'text-danger text-bold', 'default', 'N', '0', 'admin', '2024-04-18 21:23:37', 'admin', '2024-04-18 21:29:47', NULL);
INSERT INTO `sys_dict_data` VALUES (114, 0, '已退款', '5', 'aftersell_status', NULL, 'default', 'N', '0', 'admin', '2024-04-18 21:23:44', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (115, 0, '已退款', '2', 'aftersell_check_status', NULL, 'success', 'N', '0', 'admin', '2024-04-20 18:01:58', 'admin', '2024-04-22 20:48:43', NULL);
INSERT INTO `sys_dict_data` VALUES (116, 0, '已驳回', '3', 'aftersell_check_status', NULL, 'info', 'N', '0', 'admin', '2024-04-20 18:02:13', 'admin', '2024-04-20 18:30:13', NULL);
INSERT INTO `sys_dict_data` VALUES (117, 0, '发起审核', '1', 'aftersell_check_status', NULL, 'primary', 'N', '0', 'admin', '2024-04-22 20:47:29', 'admin', '2024-04-22 20:48:37', NULL);
INSERT INTO `sys_dict_data` VALUES (118, 0, '待审核', '1', 'payout_status', NULL, 'primary', 'N', '0', 'admin', '2024-04-23 09:45:51', 'admin', '2024-04-23 14:13:50', NULL);
INSERT INTO `sys_dict_data` VALUES (119, 0, '待转账', '2', 'payout_status', NULL, 'warning', 'N', '0', 'admin', '2024-04-23 09:46:04', 'admin', '2024-04-23 14:14:25', NULL);
INSERT INTO `sys_dict_data` VALUES (120, 0, '已驳回', '3', 'payout_status', NULL, 'info', 'N', '0', 'admin', '2024-04-23 09:46:18', 'admin', '2024-04-23 14:14:31', NULL);
INSERT INTO `sys_dict_data` VALUES (121, 0, '提现成功', '4', 'payout_status', NULL, 'success', 'N', '0', 'admin', '2024-04-23 09:46:36', 'admin', '2024-04-23 14:14:36', NULL);
INSERT INTO `sys_dict_data` VALUES (122, 0, '提现失败', '5', 'payout_status', NULL, 'danger', 'N', '0', 'admin', '2024-04-23 09:46:45', 'admin', '2024-04-23 14:14:44', NULL);
INSERT INTO `sys_dict_data` VALUES (123, 0, '已关闭', '6', 'payout_status', NULL, 'info', 'N', '0', 'admin', '2024-04-23 09:46:58', 'admin', '2024-04-23 14:14:50', NULL);

-- ----------------------------
-- Table structure for sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_type`;
CREATE TABLE `sys_dict_type`  (
  `dict_id` bigint NOT NULL AUTO_INCREMENT COMMENT '字典主键',
  `dict_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典名称',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_id`) USING BTREE,
  UNIQUE INDEX `dict_type`(`dict_type` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 106 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典类型表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '用户性别列表');
INSERT INTO `sys_dict_type` VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '菜单状态列表');
INSERT INTO `sys_dict_type` VALUES (3, '系统开关', 'sys_normal_disable', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '系统开关列表');
INSERT INTO `sys_dict_type` VALUES (4, '任务状态', 'sys_job_status', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '任务状态列表');
INSERT INTO `sys_dict_type` VALUES (5, '任务分组', 'sys_job_group', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '任务分组列表');
INSERT INTO `sys_dict_type` VALUES (6, '系统是否', 'sys_yes_no', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '系统是否列表');
INSERT INTO `sys_dict_type` VALUES (7, '通知类型', 'sys_notice_type', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '通知类型列表');
INSERT INTO `sys_dict_type` VALUES (8, '通知状态', 'sys_notice_status', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '通知状态列表');
INSERT INTO `sys_dict_type` VALUES (9, '操作类型', 'sys_oper_type', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '操作类型列表');
INSERT INTO `sys_dict_type` VALUES (10, '系统状态', 'sys_common_status', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '登录状态列表');
INSERT INTO `sys_dict_type` VALUES (11, '首页类型', 'home_type', '0', 'admin', '2023-05-11 14:02:13', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (12, '上架状态', 'publish_status', '0', 'admin', '2023-05-19 15:47:41', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (14, '货柜激活状态', 'container_activation_status', '0', 'admin', '2023-05-31 04:52:25', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (15, '货柜类型', 'container_type', '0', 'admin', '2023-05-31 04:53:12', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (16, '货柜外形', 'container_appearance', '0', 'admin', '2023-05-31 04:55:33', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (17, '跳转类型', 'home_jump_type', '0', 'admin', '2023-07-12 23:00:15', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (18, '加盟类型', 'alliance_type', '0', 'admin', '2023-07-22 00:16:03', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (19, '销售类型', 'sell_type', '0', 'admin', '2023-07-22 00:17:07', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (20, '加盟状态', 'alliance_status', '0', 'admin', '2023-07-22 00:17:45', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (21, '是否展示操作指南', 'is_show', '0', 'admin', '2023-08-11 16:23:02', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (22, '网点类型', 'site_type', '0', 'admin', '2023-10-24 11:19:58', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (23, '订单状态', 'order_status', '0', 'admin', '2023-10-27 17:22:23', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (24, '货柜货物状态', 'container_product_status', '0', 'admin', '2023-11-21 01:18:07', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (100, '员工提点方式', 'staff_scale', '0', 'admin', '2024-04-08 11:42:57', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (101, '代理商合作方式', 'cooperate_way', '0', 'admin', '2024-04-12 09:17:51', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (102, '支付方式', 'pay_mode', '0', 'admin', '2024-04-14 14:37:24', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (103, '售后订单状态', 'aftersell_status', '0', 'admin', '2024-04-18 21:22:21', 'admin', '2024-04-20 18:00:47', NULL);
INSERT INTO `sys_dict_type` VALUES (104, '售后审核状态', 'aftersell_check_status', '0', 'admin', '2024-04-20 18:01:15', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (105, '提现状态', 'payout_status', '0', 'admin', '2024-04-23 09:45:23', '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_job
-- ----------------------------
DROP TABLE IF EXISTS `sys_job`;
CREATE TABLE `sys_job`  (
  `job_id` bigint NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `job_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '任务名称',
  `job_group` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT 'DEFAULT' COMMENT '任务组名',
  `invoke_target` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调用目标字符串',
  `cron_expression` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'cron执行表达式',
  `misfire_policy` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '3' COMMENT '计划执行错误策略（1立即执行 2执行一次 3放弃执行）',
  `concurrent` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '是否并发执行（0允许 1禁止）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '状态（0正常 1暂停）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '备注信息',
  PRIMARY KEY (`job_id`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '定时任务调度表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_job
-- ----------------------------
INSERT INTO `sys_job` VALUES (1, '系统默认（无参）', 'DEFAULT', 'ryTask.ryNoParams', '0/10 * * * * ?', '3', '1', '1', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_job` VALUES (2, '系统默认（有参）', 'DEFAULT', 'ryTask.ryParams(\'ry\')', '0/15 * * * * ?', '3', '1', '1', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_job` VALUES (3, '系统默认（多参）', 'DEFAULT', 'ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)', '0/20 * * * * ?', '3', '1', '1', 'admin', '2024-04-01 19:57:25', '', NULL, '');

-- ----------------------------
-- Table structure for sys_job_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_job_log`;
CREATE TABLE `sys_job_log`  (
  `job_log_id` bigint NOT NULL AUTO_INCREMENT COMMENT '任务日志ID',
  `job_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '任务名称',
  `job_group` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '任务组名',
  `invoke_target` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调用目标字符串',
  `job_message` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '日志信息',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '执行状态（0正常 1失败）',
  `exception_info` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '异常信息',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`job_log_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '定时任务调度日志表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_job_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_logininfor
-- ----------------------------
DROP TABLE IF EXISTS `sys_logininfor`;
CREATE TABLE `sys_logininfor`  (
  `info_id` bigint NOT NULL AUTO_INCREMENT COMMENT '访问ID',
  `user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户账号',
  `ipaddr` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '登录IP地址',
  `login_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '登录地点',
  `browser` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '浏览器类型',
  `os` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '操作系统',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '登录状态（0成功 1失败）',
  `msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '提示消息',
  `login_time` datetime NULL DEFAULT NULL COMMENT '访问时间',
  PRIMARY KEY (`info_id`) USING BTREE,
  INDEX `idx_sys_logininfor_s`(`status` ASC) USING BTREE,
  INDEX `idx_sys_logininfor_lt`(`login_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 586 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统访问记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `menu_id` bigint NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `menu_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '菜单名称',
  `parent_id` bigint NULL DEFAULT 0 COMMENT '父菜单ID',
  `order_num` int NULL DEFAULT 0 COMMENT '显示顺序',
  `path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '路由地址',
  `component` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '组件路径',
  `query` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '路由参数',
  `is_frame` int NULL DEFAULT 1 COMMENT '是否为外链（0是 1否）',
  `is_cache` int NULL DEFAULT 0 COMMENT '是否缓存（0缓存 1不缓存）',
  `menu_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `visible` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '菜单状态（0显示 1隐藏）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '菜单状态（0正常 1停用）',
  `perms` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '权限标识',
  `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '#' COMMENT '菜单图标',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2019 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '菜单权限表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, '系统管理', 0, 11, 'system', NULL, '', 1, 0, 'M', '0', '0', '', 'system', 'admin', '2024-04-01 19:57:25', 'admin', '2024-04-02 16:03:37', '系统管理目录');
INSERT INTO `sys_menu` VALUES (2, '系统监控', 0, 11, 'monitor', NULL, '', 1, 0, 'M', '0', '0', '', 'monitor', 'admin', '2024-04-01 19:57:25', 'admin', '2024-04-02 16:03:44', '系统监控目录');
INSERT INTO `sys_menu` VALUES (3, '系统工具', 0, 12, 'tool', NULL, '', 1, 0, 'M', '0', '0', '', 'tool', 'admin', '2024-04-01 19:57:25', 'admin', '2024-04-02 16:05:51', '系统工具目录');
INSERT INTO `sys_menu` VALUES (4, '若依官网', 0, 12, 'http://yunji.vip', NULL, '', 0, 0, 'M', '1', '0', '', 'guide', 'admin', '2024-04-01 19:57:25', 'admin', '2024-04-02 16:04:29', '若依官网地址');
INSERT INTO `sys_menu` VALUES (100, '用户管理', 1, 1, 'user', 'system/user/index', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user', 'admin', '2024-04-01 19:57:25', '', NULL, '用户管理菜单');
INSERT INTO `sys_menu` VALUES (101, '角色管理', 1, 2, 'role', 'system/role/index', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples', 'admin', '2024-04-01 19:57:25', '', NULL, '角色管理菜单');
INSERT INTO `sys_menu` VALUES (102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table', 'admin', '2024-04-01 19:57:25', '', NULL, '菜单管理菜单');
INSERT INTO `sys_menu` VALUES (103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree', 'admin', '2024-04-01 19:57:25', '', NULL, '部门管理菜单');
INSERT INTO `sys_menu` VALUES (104, '岗位管理', 1, 5, 'post', 'system/post/index', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post', 'admin', '2024-04-01 19:57:25', '', NULL, '岗位管理菜单');
INSERT INTO `sys_menu` VALUES (105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict', 'admin', '2024-04-01 19:57:25', '', NULL, '字典管理菜单');
INSERT INTO `sys_menu` VALUES (106, '参数设置', 1, 7, 'config', 'system/config/index', '', 1, 0, 'C', '0', '0', 'system:config:list', 'edit', 'admin', '2024-04-01 19:57:25', '', NULL, '参数设置菜单');
INSERT INTO `sys_menu` VALUES (107, '通知公告', 1, 8, 'notice', 'system/notice/index', '', 1, 0, 'C', '0', '0', 'system:notice:list', 'message', 'admin', '2024-04-01 19:57:25', '', NULL, '通知公告菜单');
INSERT INTO `sys_menu` VALUES (108, '日志管理', 1, 9, 'log', '', '', 1, 0, 'M', '0', '0', '', 'log', 'admin', '2024-04-01 19:57:25', '', NULL, '日志管理菜单');
INSERT INTO `sys_menu` VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', 1, 0, 'C', '0', '0', 'monitor:online:list', 'online', 'admin', '2024-04-01 19:57:25', '', NULL, '在线用户菜单');
INSERT INTO `sys_menu` VALUES (110, '定时任务', 2, 2, 'job', 'monitor/job/index', '', 1, 0, 'C', '0', '0', 'monitor:job:list', 'job', 'admin', '2024-04-01 19:57:25', '', NULL, '定时任务菜单');
INSERT INTO `sys_menu` VALUES (111, '数据监控', 2, 3, 'druid', 'monitor/druid/index', '', 1, 0, 'C', '0', '0', 'monitor:druid:list', 'druid', 'admin', '2024-04-01 19:57:25', '', NULL, '数据监控菜单');
INSERT INTO `sys_menu` VALUES (112, '服务监控', 2, 4, 'server', 'monitor/server/index', '', 1, 0, 'C', '0', '0', 'monitor:server:list', 'server', 'admin', '2024-04-01 19:57:25', '', NULL, '服务监控菜单');
INSERT INTO `sys_menu` VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis', 'admin', '2024-04-01 19:57:25', '', NULL, '缓存监控菜单');
INSERT INTO `sys_menu` VALUES (114, '缓存列表', 2, 6, 'cacheList', 'monitor/cache/list', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis-list', 'admin', '2024-04-01 19:57:25', '', NULL, '缓存列表菜单');
INSERT INTO `sys_menu` VALUES (115, '表单构建', 3, 1, 'build', 'tool/build/index', '', 1, 0, 'C', '0', '0', 'tool:build:list', 'build', 'admin', '2024-04-01 19:57:25', '', NULL, '表单构建菜单');
INSERT INTO `sys_menu` VALUES (116, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin', '2024-04-01 19:57:25', '', NULL, '代码生成菜单');
INSERT INTO `sys_menu` VALUES (117, '系统接口', 3, 3, 'swagger', 'tool/swagger/index', '', 1, 0, 'C', '0', '0', 'tool:swagger:list', 'swagger', 'admin', '2024-04-01 19:57:25', '', NULL, '系统接口菜单');
INSERT INTO `sys_menu` VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', 1, 0, 'C', '0', '0', 'monitor:operlog:list', 'form', 'admin', '2024-04-01 19:57:25', '', NULL, '操作日志菜单');
INSERT INTO `sys_menu` VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', 1, 0, 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 'admin', '2024-04-01 19:57:25', '', NULL, '登录日志菜单');
INSERT INTO `sys_menu` VALUES (1000, '用户查询', 100, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1001, '用户新增', 100, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1002, '用户修改', 100, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1003, '用户删除', 100, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1004, '用户导出', 100, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1005, '用户导入', 100, 6, '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1006, '重置密码', 100, 7, '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1007, '角色查询', 101, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1008, '角色新增', 101, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1009, '角色修改', 101, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1010, '角色删除', 101, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1011, '角色导出', 101, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1012, '菜单查询', 102, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1013, '菜单新增', 102, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1014, '菜单修改', 102, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1015, '菜单删除', 102, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1016, '部门查询', 103, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1017, '部门新增', 103, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1018, '部门修改', 103, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1019, '部门删除', 103, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1020, '岗位查询', 104, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1021, '岗位新增', 104, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1022, '岗位修改', 104, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1023, '岗位删除', 104, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1024, '岗位导出', 104, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1025, '字典查询', 105, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1026, '字典新增', 105, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1027, '字典修改', 105, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1028, '字典删除', 105, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1029, '字典导出', 105, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1030, '参数查询', 106, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1031, '参数新增', 106, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1032, '参数修改', 106, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1033, '参数删除', 106, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1034, '参数导出', 106, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1035, '公告查询', 107, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1036, '公告新增', 107, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1037, '公告修改', 107, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1038, '公告删除', 107, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1039, '操作查询', 500, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1040, '操作删除', 500, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1041, '日志导出', 500, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1042, '登录查询', 501, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1043, '登录删除', 501, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1044, '日志导出', 501, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1045, '账户解锁', 501, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1046, '在线查询', 109, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1047, '批量强退', 109, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1048, '单条强退', 109, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1049, '任务查询', 110, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:query', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1050, '任务新增', 110, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:add', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1051, '任务修改', 110, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:edit', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1052, '任务删除', 110, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:remove', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1053, '状态修改', 110, 5, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1054, '任务导出', 110, 6, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:export', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1055, '生成查询', 116, 1, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1056, '生成修改', 116, 2, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1057, '生成删除', 116, 3, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1058, '导入代码', 116, 4, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1059, '预览代码', 116, 5, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1060, '生成代码', 116, 6, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1067, '用户信息', 1091, 1, 'member', 'container/member/index', NULL, 1, 0, 'C', '0', '0', 'container:member:list', '#', 'admin', '2023-05-10 05:41:04', 'admin', '2024-04-22 16:08:35', '用户菜单');
INSERT INTO `sys_menu` VALUES (1068, '用户查询', 1067, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:member:query', '#', 'admin', '2023-05-10 05:41:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1069, '用户新增', 1067, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:member:add', '#', 'admin', '2023-05-10 05:41:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1070, '用户修改', 1067, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:member:edit', '#', 'admin', '2023-05-10 05:41:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1071, '用户删除', 1067, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:member:remove', '#', 'admin', '2023-05-10 05:41:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1072, '用户导出', 1067, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:member:export', '#', 'admin', '2023-05-10 05:41:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1073, '消息管理', 1097, 1, 'home', 'container/home/index', NULL, 1, 0, 'C', '0', '0', 'container:home:list', '#', 'admin', '2023-05-11 14:20:55', 'admin', '2023-05-20 01:19:26', '首页菜单');
INSERT INTO `sys_menu` VALUES (1074, '消息查询', 1073, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:home:query', '#', 'admin', '2023-05-11 14:20:55', 'admin', '2023-05-20 01:19:30', '');
INSERT INTO `sys_menu` VALUES (1075, '消息新增', 1073, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:home:add', '#', 'admin', '2023-05-11 14:20:55', 'admin', '2023-05-20 01:19:33', '');
INSERT INTO `sys_menu` VALUES (1076, '消息修改', 1073, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:home:edit', '#', 'admin', '2023-05-11 14:20:55', 'admin', '2023-05-20 01:19:36', '');
INSERT INTO `sys_menu` VALUES (1077, '消息删除', 1073, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:home:remove', '#', 'admin', '2023-05-11 14:20:55', 'admin', '2023-05-20 01:19:39', '');
INSERT INTO `sys_menu` VALUES (1078, '消息导出', 1073, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:home:export', '#', 'admin', '2023-05-11 14:20:55', 'admin', '2023-05-20 01:19:42', '');
INSERT INTO `sys_menu` VALUES (1079, '主页帮助问答', 1097, 1, 'help', 'container/help/index', NULL, 1, 0, 'C', '0', '0', 'container:help:list', '#', 'admin', '2023-05-13 01:26:10', 'admin', '2023-05-19 04:07:07', '主页帮助问答菜单');
INSERT INTO `sys_menu` VALUES (1080, '主页帮助问答查询', 1079, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:help:query', '#', 'admin', '2023-05-13 01:26:10', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1081, '主页帮助问答新增', 1079, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:help:add', '#', 'admin', '2023-05-13 01:26:10', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1082, '主页帮助问答修改', 1079, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:help:edit', '#', 'admin', '2023-05-13 01:26:10', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1083, '主页帮助问答删除', 1079, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:help:remove', '#', 'admin', '2023-05-13 01:26:10', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1084, '主页帮助问答导出', 1079, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:help:export', '#', 'admin', '2023-05-13 01:26:10', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1085, '员工', 1092, 1, 'staff', 'container/staff/index', NULL, 1, 0, 'C', '0', '0', 'container:staff:list', '#', 'admin', '2023-05-15 14:31:31', 'admin', '2023-05-19 04:06:51', '员工菜单');
INSERT INTO `sys_menu` VALUES (1086, '员工查询', 1085, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:staff:query', '#', 'admin', '2023-05-15 14:31:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1087, '员工新增', 1085, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:staff:add', '#', 'admin', '2023-05-15 14:31:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1088, '员工修改', 1085, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:staff:edit', '#', 'admin', '2023-05-15 14:31:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1089, '员工删除', 1085, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:staff:remove', '#', 'admin', '2023-05-15 14:31:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1090, '员工导出', 1085, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:staff:export', '#', 'admin', '2023-05-15 14:31:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1091, '用户管理', 0, 1, 'user', NULL, NULL, 1, 0, 'M', '0', '0', '', 'people', 'admin', '2023-05-19 01:22:20', 'admin', '2024-04-22 15:56:06', '');
INSERT INTO `sys_menu` VALUES (1092, '员工管理', 0, 2, 'staff', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'user', 'admin', '2023-05-19 01:26:22', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1093, '网点管理', 0, 3, 'site', NULL, NULL, 1, 0, 'M', '0', '0', '', 'international', 'admin', '2023-05-19 01:26:59', 'admin', '2023-08-15 00:05:04', '');
INSERT INTO `sys_menu` VALUES (1094, '货柜管理', 0, 4, 'container', NULL, NULL, 1, 0, 'M', '0', '0', '', 'tree-table', 'admin', '2023-05-19 01:27:32', 'admin', '2024-04-08 15:08:29', '');
INSERT INTO `sys_menu` VALUES (1095, '商品管理', 0, 5, 'product', NULL, NULL, 1, 0, 'M', '0', '0', '', 'shopping', 'admin', '2023-05-19 01:28:05', 'admin', '2023-08-15 00:05:50', '');
INSERT INTO `sys_menu` VALUES (1096, '订单管理', 0, 6, 'order', NULL, NULL, 1, 0, 'M', '0', '0', '', 'money', 'admin', '2023-05-19 01:28:54', 'admin', '2023-08-15 00:05:56', '');
INSERT INTO `sys_menu` VALUES (1097, '内容管理', 0, 7, 'home', NULL, NULL, 1, 0, 'M', '1', '1', '', 'build', 'admin', '2023-05-19 01:29:15', 'admin', '2024-04-17 16:01:51', '');
INSERT INTO `sys_menu` VALUES (1098, '统计管理', 0, 8, 'statistics', NULL, NULL, 1, 0, 'M', '1', '1', '', 'chart', 'admin', '2023-05-19 01:29:30', 'admin', '2024-04-17 16:02:13', '');
INSERT INTO `sys_menu` VALUES (1099, '商品信息', 1095, 1, 'product', 'container/product/index', NULL, 1, 1, 'C', '0', '0', 'container:product:list', '#', 'admin', '2023-05-19 15:50:29', 'admin', '2023-11-21 01:37:30', '商品信息菜单');
INSERT INTO `sys_menu` VALUES (1100, '商品信息查询', 1099, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:product:query', '#', 'admin', '2023-05-19 15:50:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1101, '商品信息新增', 1099, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:product:add', '#', 'admin', '2023-05-19 15:50:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1102, '商品信息修改', 1099, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:product:edit', '#', 'admin', '2023-05-19 15:50:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1103, '商品信息删除', 1099, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:product:remove', '#', 'admin', '2023-05-19 15:50:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1104, '商品信息导出', 1099, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:product:export', '#', 'admin', '2023-05-19 15:50:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1105, '商品类型', 1095, 1, 'type', 'container/type/index', NULL, 1, 1, 'C', '0', '0', 'container:type:list', '#', 'admin', '2023-05-19 15:53:29', 'admin', '2023-11-21 01:36:52', '商品类型菜单');
INSERT INTO `sys_menu` VALUES (1106, '商品类型查询', 1105, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:type:query', '#', 'admin', '2023-05-19 15:53:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1107, '商品类型新增', 1105, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:type:add', '#', 'admin', '2023-05-19 15:53:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1108, '商品类型修改', 1105, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:type:edit', '#', 'admin', '2023-05-19 15:53:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1109, '商品类型删除', 1105, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:type:remove', '#', 'admin', '2023-05-19 15:53:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1110, '商品类型导出', 1105, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:type:export', '#', 'admin', '2023-05-19 15:53:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1111, '加盟管理', 1168, 1, 'alliance', 'container/alliance/index', NULL, 1, 0, 'C', '0', '0', 'container:alliance:list', '#', 'admin', '2023-05-26 01:21:56', 'admin', '2024-04-12 10:24:47', '加盟管理菜单');
INSERT INTO `sys_menu` VALUES (1112, '加盟管理查询', 1111, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:alliance:query', '#', 'admin', '2023-05-26 01:21:56', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1113, '加盟管理新增', 1111, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:alliance:add', '#', 'admin', '2023-05-26 01:21:56', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1114, '加盟管理修改', 1111, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:alliance:edit', '#', 'admin', '2023-05-26 01:21:56', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1115, '加盟管理删除', 1111, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:alliance:remove', '#', 'admin', '2023-05-26 01:21:56', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1116, '加盟管理导出', 1111, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:alliance:export', '#', 'admin', '2023-05-26 01:21:57', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1117, '充值配置', 1091, 1, 'recharge', 'container/recharge/index', NULL, 1, 0, 'C', '1', '1', 'container:recharge:list', '#', 'admin', '2023-05-27 15:05:04', 'admin', '2024-04-14 17:31:16', '充值配置菜单');
INSERT INTO `sys_menu` VALUES (1118, '充值配置查询', 1117, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:recharge:query', '#', 'admin', '2023-05-27 15:05:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1119, '充值配置新增', 1117, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:recharge:add', '#', 'admin', '2023-05-27 15:05:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1120, '充值配置修改', 1117, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:recharge:edit', '#', 'admin', '2023-05-27 15:05:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1121, '充值配置删除', 1117, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:recharge:remove', '#', 'admin', '2023-05-27 15:05:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1122, '充值配置导出', 1117, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:recharge:export', '#', 'admin', '2023-05-27 15:05:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1129, '商品货柜关联', 1095, 1, 'productContainer', 'container/productContainer/index', NULL, 1, 0, 'C', '1', '0', 'container:productContainer:list', '#', 'admin', '2023-05-29 06:06:52', 'admin', '2023-10-27 18:47:57', '商品货柜关联菜单');
INSERT INTO `sys_menu` VALUES (1130, '商品货柜关联查询', 1129, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:productContainer:query', '#', 'admin', '2023-05-29 06:06:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1131, '商品货柜关联新增', 1129, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:productContainer:add', '#', 'admin', '2023-05-29 06:06:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1132, '商品货柜关联修改', 1129, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:productContainer:edit', '#', 'admin', '2023-05-29 06:06:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1133, '商品货柜关联删除', 1129, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:productContainer:remove', '#', 'admin', '2023-05-29 06:06:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1134, '商品货柜关联导出', 1129, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:productContainer:export', '#', 'admin', '2023-05-29 06:06:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1135, '订单', 1096, 1, 'order', 'container/order/index', NULL, 1, 1, 'C', '0', '0', 'container:order:list', '#', 'admin', '2023-05-29 08:48:40', 'admin', '2023-11-21 01:37:36', '订单菜单');
INSERT INTO `sys_menu` VALUES (1136, '订单查询', 1135, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:order:query', '#', 'admin', '2023-05-29 08:48:40', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1137, '订单新增', 1135, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:order:add', '#', 'admin', '2023-05-29 08:48:40', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1138, '订单修改', 1135, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:order:edit', '#', 'admin', '2023-05-29 08:48:40', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1139, '订单删除', 1135, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:order:remove', '#', 'admin', '2023-05-29 08:48:40', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1140, '订单导出', 1135, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:order:export', '#', 'admin', '2023-05-29 08:48:40', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1141, '货柜', 1094, 1, 'container', 'container/container/index', NULL, 1, 1, 'C', '0', '0', 'container:container:list', '#', 'admin', '2023-05-31 05:25:54', 'admin', '2023-08-11 12:11:53', '货柜菜单');
INSERT INTO `sys_menu` VALUES (1142, '货柜查询', 1141, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:container:query', '#', 'admin', '2023-05-31 05:25:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1143, '货柜新增', 1141, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:container:add', '#', 'admin', '2023-05-31 05:25:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1144, '货柜修改', 1141, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:container:edit', '#', 'admin', '2023-05-31 05:25:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1145, '货柜删除', 1141, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:container:remove', '#', 'admin', '2023-05-31 05:25:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1146, '货柜导出', 1141, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:container:export', '#', 'admin', '2023-05-31 05:25:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1147, '网点', 1093, 1, 'site', 'container/site/index', NULL, 1, 0, 'C', '0', '0', 'container:site:list', '#', 'admin', '2023-05-31 08:51:41', '', NULL, '网点菜单');
INSERT INTO `sys_menu` VALUES (1148, '网点查询', 1147, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:site:query', '#', 'admin', '2023-05-31 08:51:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1149, '网点新增', 1147, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:site:add', '#', 'admin', '2023-05-31 08:51:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1150, '网点修改', 1147, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:site:edit', '#', 'admin', '2023-05-31 08:51:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1151, '网点删除', 1147, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:site:remove', '#', 'admin', '2023-05-31 08:51:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1152, '网点导出', 1147, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:site:export', '#', 'admin', '2023-05-31 08:51:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1159, '交易数据统计', 1098, 1, 'orderStatistics', 'statistics/index_v1.vue', NULL, 1, 1, 'C', '0', '0', '', 'clipboard', 'admin', '2023-08-14 02:14:21', 'admin', '2023-08-15 00:10:37', '');
INSERT INTO `sys_menu` VALUES (1160, '用户数据统计', 1098, 2, 'userStatistics', 'statistics/index_v2.vue', NULL, 1, 0, 'C', '0', '0', '', '404', 'admin', '2023-08-14 03:48:34', 'admin', '2023-08-15 00:10:42', '');
INSERT INTO `sys_menu` VALUES (1161, '货柜数据统计', 1098, 3, 'containerStatistics', 'statistics/index_v3.vue', NULL, 1, 0, 'C', '0', '0', '', '404', 'admin', '2023-08-14 03:49:03', 'admin', '2023-08-15 00:10:47', '');
INSERT INTO `sys_menu` VALUES (1162, '模板管理', 1095, 1, 'template', 'container/template/index', NULL, 1, 0, 'C', '0', '0', 'container:template:list', '#', 'admin', '2023-10-26 03:48:30', '', NULL, '模板管理菜单');
INSERT INTO `sys_menu` VALUES (1163, '模板管理查询', 1162, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:template:query', '#', 'admin', '2023-10-26 03:48:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1164, '模板管理新增', 1162, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:template:add', '#', 'admin', '2023-10-26 03:48:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1165, '模板管理修改', 1162, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:template:edit', '#', 'admin', '2023-10-26 03:48:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1166, '模板管理删除', 1162, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:template:remove', '#', 'admin', '2023-10-26 03:48:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1167, '模板管理导出', 1162, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:template:export', '#', 'admin', '2023-10-26 03:48:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1168, '代理管理', 0, 0, 'transaction', NULL, NULL, 1, 0, 'M', '0', '0', '', 'peoples', 'admin', '2024-01-22 16:09:05', 'admin', '2024-04-11 10:20:51', '');
INSERT INTO `sys_menu` VALUES (1169, '余额明细', 1168, 1, 'BalanceDetails', 'transaction/balanceDetails.vue', NULL, 1, 0, 'C', '1', '1', '', '#', 'admin', '2024-01-22 16:09:50', 'admin', '2024-04-19 15:55:13', '');
INSERT INTO `sys_menu` VALUES (1170, '提点设置', 1168, 3, 'PointSetting', 'transaction/pointSetting.vue', NULL, 1, 0, 'C', '1', '1', '', '#', 'admin', '2024-01-22 17:55:38', 'admin', '2024-04-19 15:55:28', '');
INSERT INTO `sys_menu` VALUES (1171, '提现申请', 1168, 2, 'Cash', 'transaction/cash.vue', NULL, 1, 0, 'C', '1', '1', '', '#', 'admin', '2024-01-22 19:56:22', 'admin', '2024-04-19 15:55:19', '');
INSERT INTO `sys_menu` VALUES (1174, '资金管理', 0, 9, 'bankroll', NULL, NULL, 1, 0, 'M', '0', '0', '', 'number', 'admin', '2024-01-29 16:45:27', 'admin', '2024-04-19 16:32:22', '');
INSERT INTO `sys_menu` VALUES (1175, '提现列表', 1174, 1, '/withdrawalList', 'transaction/withdrawalList.vue', NULL, 1, 0, 'C', '1', '1', '', '#', 'admin', '2024-01-29 16:47:18', 'admin', '2024-04-19 16:21:48', '');
INSERT INTO `sys_menu` VALUES (1176, '用户消费记录', 1067, 6, '', NULL, NULL, 1, 0, 'F', '0', '0', 'container:member:consum', '#', 'admin', '2024-03-27 15:24:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1177, '商品售卖数据', 1099, 6, '', NULL, NULL, 1, 0, 'F', '0', '0', 'container:product:sell', '#', 'admin', '2024-03-28 13:54:14', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1178, '订单详情', 1135, 6, '', NULL, NULL, 1, 0, 'F', '0', '0', 'container:order:details', '#', 'admin', '2024-03-28 15:17:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1179, '员工收益信息', 1085, 6, '', NULL, NULL, 1, 0, 'F', '0', '0', 'container:staff:income', '#', 'admin', '2024-03-28 18:06:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1180, '提现审核', 1174, 0, 'payoutsCheck', 'transaction/payousCheck/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-03-29 13:41:50', 'admin', '2024-04-19 16:31:27', '');
INSERT INTO `sys_menu` VALUES (1181, '佣金明细导出', 1180, 0, '', NULL, NULL, 1, 0, 'F', '0', '0', 'container:commission:export', '#', 'admin', '2024-03-29 14:45:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1182, '售后', 1096, 2, 'aftersell', 'container/aftersell/index', NULL, 1, 0, 'C', '0', '0', 'container:aftersell:list', '#', 'admin', '2024-03-29 15:15:33', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1183, '售后审核', 1182, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'container:aftersell:check', '#', 'admin', '2024-03-29 15:47:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1185, '货柜外形查询', 1190, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:shape:query', '#', 'admin', '2024-03-29 16:22:23', 'admin', '2024-03-29 16:28:02', '');
INSERT INTO `sys_menu` VALUES (1186, '货柜外形新增', 1190, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:shape:add', '#', 'admin', '2024-03-29 16:22:23', 'admin', '2024-03-29 16:28:12', '');
INSERT INTO `sys_menu` VALUES (1187, '货柜外形修改', 1190, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:shape:edit', '#', 'admin', '2024-03-29 16:22:23', 'admin', '2024-03-29 16:28:18', '');
INSERT INTO `sys_menu` VALUES (1188, '货柜外形删除', 1190, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:shape:remove', '#', 'admin', '2024-03-29 16:22:23', 'admin', '2024-03-29 16:28:25', '');
INSERT INTO `sys_menu` VALUES (1189, '货柜外形导出', 1190, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:shape:export', '#', 'admin', '2024-03-29 16:22:23', 'admin', '2024-03-29 16:28:39', '');
INSERT INTO `sys_menu` VALUES (1190, '货柜外形', 1094, 2, 'shape', 'container/shape/index', NULL, 1, 0, 'C', '0', '0', 'container:shape:list', '#', 'admin', '2024-03-29 16:27:34', 'admin', '2024-03-29 16:29:39', '');
INSERT INTO `sys_menu` VALUES (2000, '网点详情', 1147, 6, '', NULL, NULL, 1, 0, 'F', '0', '0', 'container:site:info', '#', 'admin', '2024-04-10 11:16:59', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2008, '代理用户信息查询', 2013, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:agent:query', '#', 'admin', '2024-04-11 19:46:35', 'admin', '2024-04-11 19:48:33', '');
INSERT INTO `sys_menu` VALUES (2009, '代理用户信息新增', 2013, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:agent:add', '#', 'admin', '2024-04-11 19:46:35', 'admin', '2024-04-11 19:48:44', '');
INSERT INTO `sys_menu` VALUES (2010, '代理用户信息修改', 2013, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:agent:edit', '#', 'admin', '2024-04-11 19:46:35', 'admin', '2024-04-11 19:48:53', '');
INSERT INTO `sys_menu` VALUES (2011, '代理用户信息删除', 2013, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:agent:remove', '#', 'admin', '2024-04-11 19:46:35', 'admin', '2024-04-11 19:49:00', '');
INSERT INTO `sys_menu` VALUES (2012, '代理用户信息导出', 2013, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'container:agent:export', '#', 'admin', '2024-04-11 19:46:35', 'admin', '2024-04-11 19:49:18', '');
INSERT INTO `sys_menu` VALUES (2013, '代理商列表', 1168, 0, 'container/agent', 'container/agent/index', NULL, 1, 0, 'C', '0', '0', 'container:agent:list', '#', 'admin', '2024-04-11 19:47:54', 'admin', '2024-04-11 19:59:44', '');
INSERT INTO `sys_menu` VALUES (2014, '代理商详情', 2013, 6, '', NULL, NULL, 1, 0, 'F', '0', '0', 'container:agent:info', '#', 'admin', '2024-04-12 09:50:24', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2015, '商品授权', 1099, 7, '', NULL, NULL, 1, 0, 'F', '0', '0', 'container:product:authorize', '#', 'admin', '2024-04-16 20:36:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2016, '提现', 1174, 0, 'payouts', 'transaction/payouts/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-04-19 14:43:07', 'admin', '2024-04-19 14:49:10', '');
INSERT INTO `sys_menu` VALUES (2017, '提现审核', 1180, 2, '', NULL, NULL, 1, 0, 'F', '0', '0', 'transaction:payout:check', '#', 'admin', '2024-04-23 14:25:02', 'admin', '2024-04-23 14:25:32', '');
INSERT INTO `sys_menu` VALUES (2018, '货柜日志', 1094, 3, 'records', 'container/records/index', NULL, 1, 0, 'C', '0', '0', NULL, '#', 'admin', '2024-04-23 17:31:36', '', NULL, '');

-- ----------------------------
-- Table structure for sys_notice
-- ----------------------------
DROP TABLE IF EXISTS `sys_notice`;
CREATE TABLE `sys_notice`  (
  `notice_id` int NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `notice_title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '公告标题',
  `notice_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '公告类型（1通知 2公告）',
  `notice_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '公告内容',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '公告状态（0正常 1关闭）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `qrcode` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '货柜二维码',
  `container_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '货柜名称',
  `province_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省份名称',
  `province_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省份代码',
  `city_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '城市名称',
  `city_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '城市代码',
  `county_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区县名称',
  `county_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区县代码',
  `region` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '网点地址',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '网点详细地址',
  `ordinal` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '货柜格子序号',
  `current_ordinal` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '当前存在格子序号',
  `empty_cell_nums` int NULL DEFAULT NULL COMMENT '空格数量',
  `sub_title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品标题',
  PRIMARY KEY (`notice_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 88 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '通知公告表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_notice
-- ----------------------------

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_oper_log`;
CREATE TABLE `sys_oper_log`  (
  `oper_id` bigint NOT NULL AUTO_INCREMENT COMMENT '日志主键',
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '模块标题',
  `business_type` int NULL DEFAULT 0 COMMENT '业务类型（0其它 1新增 2修改 3删除）',
  `method` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '方法名称',
  `request_method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '请求方式',
  `operator_type` int NULL DEFAULT 0 COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
  `oper_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '操作人员',
  `dept_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '部门名称',
  `oper_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '请求URL',
  `oper_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '主机地址',
  `oper_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '操作地点',
  `oper_param` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '请求参数',
  `json_result` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '返回参数',
  `status` int NULL DEFAULT 0 COMMENT '操作状态（0正常 1异常）',
  `error_msg` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '错误消息',
  `oper_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `cost_time` bigint NULL DEFAULT 0 COMMENT '消耗时间',
  PRIMARY KEY (`oper_id`) USING BTREE,
  INDEX `idx_sys_oper_log_bt`(`business_type` ASC) USING BTREE,
  INDEX `idx_sys_oper_log_s`(`status` ASC) USING BTREE,
  INDEX `idx_sys_oper_log_ot`(`oper_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1171 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '操作日志记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_post`;
CREATE TABLE `sys_post`  (
  `post_id` bigint NOT NULL AUTO_INCREMENT COMMENT '岗位ID',
  `post_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '岗位编码',
  `post_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '岗位名称',
  `post_sort` int NOT NULL COMMENT '显示顺序',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`post_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '岗位信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_post
-- ----------------------------
INSERT INTO `sys_post` VALUES (1, 'ceo', '董事长', 1, '0', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_post` VALUES (2, 'se', '项目经理', 2, '0', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_post` VALUES (3, 'hr', '人力资源', 3, '0', 'admin', '2024-04-01 19:57:25', '', NULL, '');
INSERT INTO `sys_post` VALUES (4, 'user', '普通员工', 4, '0', 'admin', '2024-04-01 19:57:25', '', NULL, '');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` bigint NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '角色名称',
  `role_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '角色权限字符串',
  `role_sort` int NOT NULL COMMENT '显示顺序',
  `data_scope` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
  `menu_check_strictly` tinyint(1) NULL DEFAULT 1 COMMENT '菜单树选择项是否关联显示',
  `dept_check_strictly` tinyint(1) NULL DEFAULT 1 COMMENT '部门树选择项是否关联显示',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '角色状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 103 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'admin', 1, '1', 1, 1, '0', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '超级管理员');
INSERT INTO `sys_role` VALUES (2, '普通角色', 'common', 2, '2', 1, 1, '0', '0', 'admin', '2024-04-01 19:57:25', '', NULL, '普通角色');
INSERT INTO `sys_role` VALUES (100, '代理商', '11', 2, '1', 1, 1, '0', '0', 'admin', '2024-04-12 09:40:08', 'admin', '2024-04-23 10:42:43', NULL);

-- ----------------------------
-- Table structure for sys_role_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_dept`;
CREATE TABLE `sys_role_dept`  (
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `dept_id` bigint NOT NULL COMMENT '部门ID',
  PRIMARY KEY (`role_id`, `dept_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色和部门关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role_dept
-- ----------------------------
INSERT INTO `sys_role_dept` VALUES (2, 100);
INSERT INTO `sys_role_dept` VALUES (2, 101);
INSERT INTO `sys_role_dept` VALUES (2, 105);

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `menu_id` bigint NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色和菜单关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 3);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 4);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 100);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 101);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 102);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 103);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 104);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 105);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 106);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 107);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 108);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 109);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 110);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 111);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 112);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 113);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 114);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 115);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 116);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 117);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 500);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 501);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1000);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1001);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1002);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1003);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1004);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1005);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1006);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1007);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1008);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1009);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1010);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1011);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1012);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1013);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1014);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1015);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1016);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1017);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1018);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1019);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1020);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1021);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1022);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1023);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1024);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1025);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1026);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1027);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1028);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1029);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1030);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1031);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1032);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1033);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1034);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1035);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1036);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1037);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1038);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1039);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1040);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1041);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1042);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1043);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1044);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1045);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1046);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1047);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1048);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1049);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1050);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1051);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1052);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1053);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1054);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1055);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1056);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1057);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1058);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1059);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1060);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1067);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1068);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1072);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1085);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1086);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1087);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1088);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1089);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1090);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1091);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1092);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1093);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1094);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1095);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1096);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1099);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1100);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1101);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1102);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1103);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1104);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1105);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1106);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1107);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1108);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1109);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1111);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1112);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1113);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1114);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1115);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1116);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1129);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1130);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1131);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1132);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1133);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1134);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1135);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1136);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1137);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1138);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1139);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1140);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1141);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1142);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1143);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1144);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1145);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1146);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1147);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1148);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1149);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1150);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1151);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1152);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1162);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1163);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1164);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1165);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1166);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1168);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1174);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1175);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1176);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1177);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1178);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1179);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1180);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1181);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1182);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1183);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1185);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1186);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1187);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1188);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 1190);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2000);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2008);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2009);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2010);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2011);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2012);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2013);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2014);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2015);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2017);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2018);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2021);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2022);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2023);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2027);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2028);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2030);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2031);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2034);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (2, 2035);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1085);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1086);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1087);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1088);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1089);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1090);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1092);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1093);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1094);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1095);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1096);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1098);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1099);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1100);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1104);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1105);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1106);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1129);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1130);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1131);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1132);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1133);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1134);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1135);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1136);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1140);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1141);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1142);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1144);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1146);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1147);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1148);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1149);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1150);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1151);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1152);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1159);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1160);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1161);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1162);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1163);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1164);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1165);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1166);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1174);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1177);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1178);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1179);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1185);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 1190);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2000);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2016);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2018);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2019);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2020);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2021);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2022);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2023);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2024);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2025);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2026);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2028);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2030);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2032);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2033);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (100, 2034);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1085);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1086);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1087);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1088);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1089);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1090);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1092);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1094);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1095);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1096);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1099);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1100);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1104);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1105);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1106);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1110);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1135);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1136);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1140);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1141);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1142);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1144);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1146);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1162);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1163);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1164);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1165);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1166);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1167);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1174);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1175);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1177);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1178);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1179);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1185);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1189);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 1190);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 2016);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 2018);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 2019);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 2020);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 2021);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 2022);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 2023);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 2024);
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES (105, 2025);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `dept_id` bigint NULL DEFAULT NULL COMMENT '部门ID',
  `user_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户账号',
  `nick_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户昵称',
  `user_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '00' COMMENT '用户类型（00系统用户）',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户邮箱',
  `phonenumber` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '手机号码',
  `sex` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '用户性别（0男 1女 2未知）',
  `avatar` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '头像地址',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '密码',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '帐号状态（0正常 1停用）',
  `earn_amount` decimal(16, 2) NULL DEFAULT 0.00 COMMENT '累计收益',
  `cash_amount` decimal(16, 2) NULL DEFAULT 0.00 COMMENT '提现金额',
  `remain_amount` decimal(16, 2) NULL DEFAULT 0.00 COMMENT '账户余额',
  `frozen_amount` decimal(16, 2) NULL DEFAULT 0.00 COMMENT '冻结金额',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `login_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '最后登录IP',
  `login_date` datetime NULL DEFAULT NULL COMMENT '最后登录时间',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 119 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 103, 'admin', '云集互联', '00', 'yjhl@163.com', '15888888888', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', -1.01, 0.00, 0.00, 0.00, '0', '127.0.0.1', '2024-04-23 17:29:22', 'admin', '2024-04-01 19:57:25', '系统收益', '2024-04-23 17:29:21', '管理员');
INSERT INTO `sys_user` VALUES (2, 105, 'yjhl', '云集互联', '00', 'yjhl@qq.com', '15666666666', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', 0.00, 0.00, 0.00, 0.00, '0', '127.0.0.1', '2024-04-01 19:57:25', 'admin', '2024-04-01 19:57:25', '', NULL, '测试员');

-- ----------------------------
-- Table structure for sys_user_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_post`;
CREATE TABLE `sys_user_post`  (
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `post_id` bigint NOT NULL COMMENT '岗位ID',
  PRIMARY KEY (`user_id`, `post_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户与岗位关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_post
-- ----------------------------
INSERT INTO `sys_user_post` VALUES (1, 1);
INSERT INTO `sys_user_post` VALUES (2, 2);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`user_id`, `role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户和角色关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (2, 2);
INSERT INTO `sys_user_role` VALUES (102, 100);
INSERT INTO `sys_user_role` VALUES (103, 100);
INSERT INTO `sys_user_role` VALUES (106, 100);
INSERT INTO `sys_user_role` VALUES (107, 100);
INSERT INTO `sys_user_role` VALUES (108, 100);
INSERT INTO `sys_user_role` VALUES (109, 100);
INSERT INTO `sys_user_role` VALUES (111, 100);
INSERT INTO `sys_user_role` VALUES (118, 100);

-- ----------------------------
-- Table structure for t_agent_site
-- ----------------------------
DROP TABLE IF EXISTS `t_agent_site`;
CREATE TABLE `t_agent_site`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT,
  `site_id` int NOT NULL COMMENT '网点主键id',
  `agent_id` int NOT NULL COMMENT '代理主键id',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态 0-未删除 1-已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 134 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代理站点关联表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of t_agent_site
-- ----------------------------

-- ----------------------------
-- Table structure for t_bind_code
-- ----------------------------
DROP TABLE IF EXISTS `t_bind_code`;
CREATE TABLE `t_bind_code`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `chip_sn` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备标识编码',
  `random_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '随机二维码编码',
  `del_flag` int NOT NULL COMMENT '删除状态 0-存在 1-已删除',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '跟新时间',
  `status` int NULL DEFAULT 0 COMMENT '绑定状态 0-未绑 1-已绑',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 159 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '二维码绑定表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_bind_code
-- ----------------------------
INSERT INTO `t_bind_code` VALUES (1, '861561065612060', '1R2PK5605298080J', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (2, '861561065610890', '1R2PK56052981017', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (3, '861561065612250', '1R2PK56052980940', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (4, '861561065612102', '1R2PK56052981028', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (5, '861561065606658', '1R2PK56052980951', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (6, '861561065607086', '1R2PK5605298088S', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (7, '861561065607318', '1R2PK5605298081K', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (8, '861561065607649', '1R2PK56052981039', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (9, '861561065604307', '1R2PK56052980962', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (10, '861561065607029', '1R2PK5605298089T', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (11, '861561065603192', '1R2PK5605298104A', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (12, '861561065605254', '1R2PK56052980973', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (13, '861561065605395', '1R2PK56052980984', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (14, '861561065612177', '1R2PK5605298105B', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (15, '861561065612573', '1R2PK5605298085P', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (16, '861561065608415', '1R2PK5605298092W', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (17, '861561065610726', '1R2PK5605298106C', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (18, '861561065612664', '1R2PK56052981006', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (19, '861561065604893', '1R2PK5605298093X', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (20, '861561065606872', '1R2PK5605298086Q', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (21, '861561065603903', '1R2PK5605298107D', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (22, '861561065611294', '1R2PK5605298108E', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (23, '861561065610965', '1R2PK5605298115M', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (24, '861561065604638', '1R2PK56052990047', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (25, '861561065606369', '1R2PK5605299011E', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (26, '861561065611989', '1R2PK5605298109F', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (27, '861561065606112', '1R2PK5605298116N', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (28, '861561065607714', '1R2PK56052990058', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (29, '861561065609918', '1R2PK5605299012F', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (30, '861561065602996', '1R2PK5605298110G', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (31, '861561065605890', '1R2PK5605298117P', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (32, '861561065605098', '1R2PK56052990069', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (33, '861561065608936', '1R2PK56052990003', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (34, '861561065603259', '1R2PK5605299007A', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (35, '861561065609785', '1R2PK5605299014H', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (36, '861561065603440', '1R2PK56052990014', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (37, '861561065606963', '1R2PK5605298112J', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (38, '861561065607862', '1R2PK5605299015J', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (39, '861561065610767', '1R2PK5605299009C', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (40, '861561065605312', '1R2PK5605299016K', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (41, '861561065605957', '1R2PK5605299017L', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (42, '861561065610080', '1R2PK56052990025', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (43, '861561065608472', '1R2PK5605299010D', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (44, '861561065611021', '1R2PK56052990036', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (45, '861561065607268', '1R2PK5605298113K', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (46, '861561065610627', '1R2PK5605298114L', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (47, '861561065604489', '1R2PK5605298024S', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (48, '861561065607300', '1R2PK56052980311', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (49, '861561065612086', '1R2PK56052980388', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (50, '861561065607847', '1R2PK5605298025T', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (51, '861561065605619', '1R2PK56052980322', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (52, '861561065609504', '1R2PK56052980399', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (53, '861561065612847', '1R2PK5605298045F', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (54, '861561065607938', '1R2PK5605298046G', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (55, '861561065610593', '1R2PK5605298047H', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (56, '861561065611062', '1R2PK5605298026U', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (57, '861561065605726', '1R2PK56052980333', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (58, '861561065604315', '1R2PK5605298040A', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (59, '861561065604364', '1R2PK5605298027V', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (60, '861561065603655', '1R2PK56052980344', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (61, '861561065610601', '1R2PK5605298041B', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (62, '861561065610973', '1R2PK5605298028W', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (63, '861561065607722', '1R2PK56052980355', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (64, '861561065611153', '1R2PK5605298029X', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (65, '861561065602863', '1R2PK5605298042C', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (66, '861561065605056', '1R2PK56052980366', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (67, '861561065611039', '1R2PK5605298043D', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (68, '861561065604083', '1R2PK5605298049K', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (69, '861561065608993', '1R2PK5605298050L', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (70, '861561065607920', '1R2PK56052980300', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (71, '861561065603150', '1R2PK56052980377', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (72, '861561065612037', '1R2PK5605298051M', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (73, '861561065604729', '1R2PK5605298044E', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (74, '861561065606856', '1R2PK56052980664', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (75, '861561065606757', '1R2PK5605298073B', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (76, '861561065609546', '1R2PK5605298053P', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (77, '861561065605379', '1R2PK5605298060W', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (78, '861561065608266', '1R2PK56052980675', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (79, '861561065611823', '1R2PK5605298074C', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (80, '861561065606831', '1R2PK5605298061X', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (81, '861561065603242', '1R2PK5605298054Q', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (82, '861561065607417', '1R2PK56052980686', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (83, '861561065606948', '1R2PK5605298075D', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (84, '861561065602905', '1R2PK56052980620', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (85, '861561065609173', '1R2PK5605298055R', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (86, '861561065607532', '1R2PK56052980697', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (87, '861561065610643', '1R2PK5605298076E', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (88, '861561065609223', '1R2PK56052980708', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (89, '861561065607276', '1R2PK5605298056S', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (90, '861561065604372', '1R2PK5605298077F', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (91, '861561065611765', '1R2PK56052980642', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (92, '861561065609777', '1R2PK5605298057T', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (93, '861561065603044', '1R2PK5605298091V', 0, NULL, NULL, 1);
INSERT INTO `t_bind_code` VALUES (94, '861561065606179', '1R2PK56052980653', 0, NULL, NULL, 1);

-- ----------------------------
-- Table structure for t_bind_code_logs
-- ----------------------------
DROP TABLE IF EXISTS `t_bind_code_logs`;
CREATE TABLE `t_bind_code_logs`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `random_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '随机二维码编码',
  `chip_sn` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '芯片Sn',
  `operator_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人姓名',
  `operate_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `operate_type` int NULL DEFAULT NULL COMMENT '操作类型 1-绑定 2-解绑 3-停用',
  `del_flag` int NULL DEFAULT NULL COMMENT '删除状态 0、正常；1、已删除',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 236 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '二维码绑定日志表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_bind_code_logs
-- ----------------------------

-- ----------------------------
-- Table structure for t_container
-- ----------------------------
DROP TABLE IF EXISTS `t_container`;
CREATE TABLE `t_container`  (
  `container_id` bigint NOT NULL AUTO_INCREMENT,
  `container_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '货柜名称',
  `chip_sn` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '芯片sn',
  `chip_imei` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '芯片imei',
  `qrcode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '二维码',
  `online_status` int NULL DEFAULT 0 COMMENT '在线状态 0-离线 1-在线',
  `online_time` datetime NULL DEFAULT NULL COMMENT '最后在线时间',
  `use_status` int NULL DEFAULT 0 COMMENT '使用状态 0-启用:1-停用:2-未绑定',
  `use_time` datetime NULL DEFAULT NULL COMMENT '货柜激活时间',
  `type_id` bigint NULL DEFAULT NULL COMMENT '货柜类型ID',
  `type_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '货柜类型名称',
  `shape_id` bigint NULL DEFAULT NULL COMMENT '货柜外形ID',
  `shape_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '货柜外形名称',
  `nums` int NULL DEFAULT NULL COMMENT '货柜储物格数',
  `template_id` bigint NULL DEFAULT NULL COMMENT '模板ID',
  `template_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '模板名称',
  `agent_id` bigint NULL DEFAULT NULL COMMENT '代理id',
  `agent_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '代理姓名',
  `staff_id` bigint NULL DEFAULT NULL COMMENT '绑定的员工id',
  `staff_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '员工名称',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态 0-未删除 1-已删除',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人名称',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人名称',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`container_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 65 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '货柜表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_container
-- ----------------------------
INSERT INTO `t_container` VALUES (1, '柜20240409083921', 'M332Y11BHD092100921', '861561065612060', '1R2PK5605298080J', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (2, '柜20240410155633', 'M332Y11BHD092100804', '861561065610890', '1R2PK56052981017', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (3, '柜20240410161832', 'M332Y11BHD092100940', '861561065612250', '1R2PK56052980940', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (4, '柜20240410171447', 'M332Y11BHD092100925', '861561065612102', '1R2PK56052981028', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (5, '柜20240410195812', 'M332Y11BHD092100380', '861561065606658', '1R2PK56052980951', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (6, '柜20240411091624', 'M332Y11BHD092100423', '861561065607086', '1R2PK5605298088S', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (7, '柜20240411105601', 'M332Y11BHD092100446', '861561065607318', '1R2PK5605298081K', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (8, '柜20240411133806', 'M332Y11BHD092100479', '861561065607649', '1R2PK56052981039', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (9, '柜20240411142404', 'M332Y11BHD092100145', '861561065604307', '1R2PK56052980962', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (10, '柜20240411153520', 'M332Y11BHD092100417', '861561065607029', '1R2PK5605298089T', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (11, '柜20240411170155', 'M332Y11BHD092100034', '861561065603192', '1R2PK5605298104A', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (12, '柜20240411180530', 'M332Y11BHD092100240', '861561065605254', '1R2PK56052980973', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (13, '柜20240412082011', 'M332Y11BHD092100254', '861561065605395', '1R2PK56052980984', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (14, '柜20240412091308', 'M332Y11BHD092100932', '861561065612177', '1R2PK5605298105B', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (15, '柜20240412093224', 'M332Y11BHD092100972', '861561065612573', '1R2PK5605298085P', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (16, '柜20240412101614', 'M332Y11BHD092100556', '861561065608415', '1R2PK5605298092W', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (17, '柜20240412150324', 'M332Y11BHD092100787', '861561065610726', '1R2PK5605298106C', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (18, '柜20240412151941', 'M332Y11BHD092100981', '861561065612664', '1R2PK56052981006', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (19, '柜20240412153350', 'M332Y11BHD092100204', '861561065604893', '1R2PK5605298093X', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (20, '柜20240412154755', 'M332Y11BHD092100402', '861561065606872', '1R2PK5605298086Q', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (21, '柜20240412160520', 'M332Y11BHD092100105', '861561065603903', '1R2PK5605298107D', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (22, '柜20240412162959', 'M332Y11BHD092100844', '861561065611294', '1R2PK5605298108E', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (23, '柜20240412164208', 'M332Y11BHD092100811', '861561065610965', '1R2PK5605298115M', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (24, '柜20240412170214', 'M332Y11BHD092100178', '861561065604638', '1R2PK56052990047', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (25, '柜20240412171650', 'M332Y11BHD092100351', '861561065606369', '1R2PK5605299011E', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (26, '柜20240412181955', 'M332Y11BHD092100913', '861561065611989', '1R2PK5605298109F', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (27, '柜20240412182855', 'M332Y11BHD092100326', '861561065606112', '1R2PK5605298116N', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (28, '柜20240412184745', 'M332Y11BHD092100486', '861561065607714', '1R2PK56052990058', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (29, '柜20240412190049', 'M332Y11BHD092100706', '861561065609918', '1R2PK5605299012F', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (30, '柜20240412191350', 'M332Y11BHD092100014', '861561065602996', '1R2PK5605298110G', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (31, '柜20240412193654', 'M332Y11BHD092100304', '861561065605890', '1R2PK5605298117P', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (32, '柜20240412195020', 'M332Y11BHD092100224', '861561065605098', '1R2PK56052990069', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (33, '柜20240413085109', 'M332Y11BHD092100608', '861561065608936', '1R2PK56052990003', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (34, '柜20240413090703', 'M332Y11BHD092100040', '861561065603259', '1R2PK5605299007A', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (35, '柜20240413093110', 'M332Y11BHD092100693', '861561065609785', '1R2PK5605299014H', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (36, '柜20240413102535', 'M332Y11BHD092100059', '861561065603440', '1R2PK56052990014', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (37, '柜20240413105135', 'M332Y11BHD092100411', '861561065606963', '1R2PK5605298112J', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (38, '柜20240413110329', 'M332Y11BHD092100501', '861561065607862', '1R2PK5605299015J', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (39, '柜20240413111707', 'M332Y11BHD092100791', '861561065610767', '1R2PK5605299009C', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (40, '柜20240413113903', 'M332Y11BHD092100246', '861561065605312', '1R2PK5605299016K', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (41, '柜20240413115147', 'M332Y11BHD092100310', '861561065605957', '1R2PK5605299017L', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (42, '柜20240413120131', 'M332Y11BHD092100723', '861561065610080', '1R2PK56052990025', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (43, '柜20240413125321', 'M332Y11BHD092100562', '861561065608472', '1R2PK5605299010D', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (44, '柜20240413130457', 'M332Y11BHD092100817', '861561065611021', '1R2PK56052990036', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (45, '柜20240413131833', 'M332Y11BHD092100441', '861561065607268', '1R2PK5605298113K', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (46, '柜20240413133145', 'M332Y11BHD092100777', '861561065610627', '1R2PK5605298114L', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (47, '柜20240413134930', 'M332Y11BHD092100163', '861561065604489', '1R2PK5605298024S', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (48, '柜20240413140743', 'M332Y11BHD092100445', '861561065607300', '1R2PK56052980311', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (49, '柜20240413141817', 'M332Y11BHD092100923', '861561065612086', '1R2PK56052980388', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (50, '柜20240413143053', 'M332Y11BHD092100499', '861561065607847', '1R2PK5605298025T', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (51, '柜20240413144501', 'M332Y11BHD092100276', '861561065605619', '1R2PK56052980322', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (52, '柜20240413145657', 'M332Y11BHD092100665', '861561065609504', '1R2PK56052980399', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (53, '柜20240413151741', 'M332Y11BHD092100999', '861561065612847', '1R2PK5605298045F', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (54, '柜20240413152722', 'M332Y11BHD092100508', '861561065607938', '1R2PK5605298046G', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (55, '柜20240413154009', 'M332Y11BHD092100774', '861561065610593', '1R2PK5605298047H', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (56, '柜20240413155316', 'M332Y11BHD092100821', '861561065611062', '1R2PK5605298026U', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (57, '柜20240413160920', 'M332Y11BHD092100287', '861561065605726', '1R2PK56052980333', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (58, '柜20240413161912', 'M332Y11BHD092100146', '861561065604315', '1R2PK5605298040A', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (59, '柜20240413163721', 'M332Y11BHD092100151', '861561065604364', '1R2PK5605298027V', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (60, '柜20240413164733', 'M332Y11BHD092100080', '861561065603655', '1R2PK56052980344', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (61, '柜20240413171020', 'M332Y11BHD092100775', '861561065610601', '1R2PK5605298041B', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (62, '柜20240413180122', 'M332Y11BHD092100812', '861561065610973', '1R2PK5605298028W', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (63, '柜20240413181424', 'M332Y11BHD092100487', '861561065607722', '1R2PK56052980355', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (64, '柜20240413182916', 'M332Y11BHD092100830', '861561065611153', '1R2PK5605298029X', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (65, '柜20240413183823', 'M332Y11BHD092100001', '861561065602863', '1R2PK5605298042C', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (66, '柜20240413185444', 'M332Y11BHD092100220', '861561065605056', '1R2PK56052980366', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (67, '柜20240413190550', 'M332Y11BHD092100818', '861561065611039', '1R2PK5605298043D', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (68, '柜20240413191942', 'M332Y11BHD092100123', '861561065604083', '1R2PK5605298049K', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (69, '柜20240413193418', 'M332Y11BHD092100614', '861561065608993', '1R2PK5605298050L', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (70, '柜20240415081522', 'M332Y11BHD092100507', '861561065607920', '1R2PK56052980300', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (71, '柜20240415082831', 'M332Y11BHD092100030', '861561065603150', '1R2PK56052980377', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (72, '柜20240415084027', 'M332Y11BHD092100918', '861561065612037', '1R2PK5605298051M', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (73, '柜20240415085126', 'M332Y11BHD092100187', '861561065604729', '1R2PK5605298044E', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (74, '柜20240415093550', 'M332Y11BHD092100400', '861561065606856', '1R2PK56052980664', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (75, '柜20240415094612', 'M332Y11BHD092100390', '861561065606757', '1R2PK5605298073B', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (76, '柜20240415095919', 'M332Y11BHD092100669', '861561065609546', '1R2PK5605298053P', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (77, '柜20240415101211', 'M332Y11BHD092100252', '861561065605379', '1R2PK5605298060W', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (78, '柜20240415102639', 'M332Y11BHD092100541', '861561065608266', '1R2PK56052980675', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (79, '柜20240415103917', 'M332Y11BHD092100897', '861561065611823', '1R2PK5605298074C', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (80, '柜20240415105038', 'M332Y11BHD092100398', '861561065606831', '1R2PK5605298061X', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (81, '柜20240415110241', 'M332Y11BHD092100039', '861561065603242', '1R2PK5605298054Q', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (82, '柜20240415111919', 'M332Y11BHD092100456', '861561065607417', '1R2PK56052980686', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (83, '柜20240415113105', 'M332Y11BHD092100409', '861561065606948', '1R2PK5605298075D', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (84, '柜20240415114642', 'M332Y11BHD092100005', '861561065602905', '1R2PK56052980620', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (85, '柜20240415115645', 'M332Y11BHD092100632', '861561065609173', '1R2PK5605298055R', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (86, '柜20240415135626', 'M332Y11BHD092100468', '861561065607532', '1R2PK56052980697', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (87, '柜20240415141634', 'M332Y11BHD092100779', '861561065610643', '1R2PK5605298076E', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (88, '柜20240415143743', 'M332Y11BHD092100637', '861561065609223', '1R2PK56052980708', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (89, '柜20240415154720', 'M332Y11BHD092100442', '861561065607276', '1R2PK5605298056S', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (90, '柜20240415155809', 'M332Y11BHD092100152', '861561065604372', '1R2PK5605298077F', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (91, '柜20240415162434', 'M332Y11BHD092100891', '861561065611765', '1R2PK56052980642', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (92, '柜20240415162650', 'M332Y11BHD092100692', '861561065609777', '1R2PK5605298057T', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (93, '柜20240416083307', 'M332Y11BHD092100019', '861561065603044', '1R2PK5605298091V', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_container` VALUES (94, '柜20240416102217', 'M332Y11BHD092100332', '861561065606179', '1R2PK56052980653', 0, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for t_container_cell
-- ----------------------------
DROP TABLE IF EXISTS `t_container_cell`;
CREATE TABLE `t_container_cell`  (
  `cell_id` int NOT NULL AUTO_INCREMENT,
  `container_id` bigint NULL DEFAULT NULL COMMENT '货柜ID',
  `ordinal` int NULL DEFAULT NULL COMMENT '格子号',
  `product_id` int NULL DEFAULT NULL COMMENT '商品ID',
  `product_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品名称',
  `unlock` int NULL DEFAULT 1 COMMENT '开锁状态(0-开启 1-关闭)',
  `status` int NULL DEFAULT 0 COMMENT '格子状态 0-无商品 1-有商品',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态 0-未删除 1-已删除',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人名称',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人名称',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`cell_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 957 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '货柜格子信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_container_cell
-- ----------------------------

-- ----------------------------
-- Table structure for t_container_logs
-- ----------------------------
DROP TABLE IF EXISTS `t_container_logs`;
CREATE TABLE `t_container_logs`  (
  `operate_id` bigint NOT NULL AUTO_INCREMENT COMMENT '日志主键',
  `operate_type` int NULL DEFAULT 0 COMMENT '业务类型(0:未知操作;1:货柜操作;2:货柜检查;3:固件版本;4:固件升级;9:心跳信息;)',
  `operate_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `operate_param` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '请求参数',
  `operate_status` int NULL DEFAULT 0 COMMENT '操作状态(0:成功;1:失败;)',
  `order_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单流水号',
  `qrcode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '二维码',
  `chip_sn` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '芯片SN',
  `chip_imei` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '芯片IMEI',
  `user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户ID',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户名称',
  `user_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '00' COMMENT '用户类别(0:未知用户;1:后台用户;2:用户端用户;3:员工端用户;)',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户手机号',
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '模块标题',
  `message_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '控制唯一id',
  `error_text` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '错误消息',
  `result_text` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '返回参数',
  `result_time` datetime NULL DEFAULT NULL COMMENT '返回时间',
  PRIMARY KEY (`operate_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3286 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '操作日志记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_container_logs
-- ----------------------------

-- ----------------------------
-- Table structure for t_container_shape
-- ----------------------------
DROP TABLE IF EXISTS `t_container_shape`;
CREATE TABLE `t_container_shape`  (
  `shape_id` bigint NOT NULL AUTO_INCREMENT COMMENT '外形ID',
  `shape_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '外形名称',
  `nums` int NULL DEFAULT 0 COMMENT '格子数',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态 0-未删除 1-已删除',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人名称',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人名称',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`shape_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 29 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '货柜外形表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_container_shape
-- ----------------------------

-- ----------------------------
-- Table structure for t_container_site
-- ----------------------------
DROP TABLE IF EXISTS `t_container_site`;
CREATE TABLE `t_container_site`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `container_id` bigint NULL DEFAULT NULL COMMENT '货柜ID',
  `site_id` bigint NULL DEFAULT NULL COMMENT '站点ID',
  `status` int NULL DEFAULT 0 COMMENT '状态(0 正常 1 删除)',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人名称',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人名称',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 199 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '货柜站点关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_container_site
-- ----------------------------

-- ----------------------------
-- Table structure for t_order
-- ----------------------------
DROP TABLE IF EXISTS `t_order`;
CREATE TABLE `t_order`  (
  `order_id` bigint NOT NULL AUTO_INCREMENT COMMENT '订单ID',
  `order_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单流水号',
  `pay_mode` int NULL DEFAULT 0 COMMENT '支付方式 (0:余额支付;1:微信支付;2:阿里支付;)',
  `pay_time` datetime NULL DEFAULT NULL COMMENT '支付时间',
  `pay_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '第三方支付流水号',
  `total_amount` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '支付金额',
  `actual_amount` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '实付金额',
  `minus_amount` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '优惠金额',
  `refund_id` bigint NULL DEFAULT NULL COMMENT '退款ID',
  `refund_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '第三方退款流水号',
  `refund_time` datetime NULL DEFAULT NULL COMMENT '退款时间',
  `order_status` int NULL DEFAULT 0 COMMENT '订单状态 (0:待支付;1:支付成功;2:已完成;3:申请退款;4:退款中;5:已退款;6:支付失败;7:已关闭;)',
  `open_cabinet` int NULL DEFAULT 0 COMMENT '开柜状态 (0:未开柜;1:已开柜;)',
  `send_product` int NULL DEFAULT 0 COMMENT '发货状态 (0:未发货;1:已发货;)',
  `member_id` bigint NULL DEFAULT NULL COMMENT '顾客ID',
  `member_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '顾客昵称',
  `member_phone` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '顾客电话',
  `open_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信openid',
  `agent_id` bigint NULL DEFAULT NULL COMMENT '代理ID',
  `agent_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '代理昵称',
  `agent_phone` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '代理电话',
  `staff_id` bigint NULL DEFAULT NULL COMMENT '员工ID',
  `staff_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '员工昵称',
  `staff_phone` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '员工电话',
  `site_id` bigint NULL DEFAULT NULL COMMENT '网点ID',
  `site_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '网点名称',
  `contact_id` bigint NULL DEFAULT NULL COMMENT '联系人ID',
  `contact_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系人电话',
  `contact_phone` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系人电话',
  `province_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省份名称',
  `province_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省份代码',
  `city_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '城市名称',
  `city_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '城市代码',
  `county_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区县名称',
  `county_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区县代码',
  `region` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '网点地址',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '网点详细地址',
  `product_id` bigint NULL DEFAULT NULL COMMENT '商品ID',
  `product_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品名称',
  `product_type` int NULL DEFAULT NULL COMMENT '商品类型',
  `product_nums` int NULL DEFAULT NULL COMMENT '商品数量',
  `product_units` int NULL DEFAULT NULL COMMENT '商品单位',
  `sku` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品SKU',
  `sub_title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品副标题',
  `album_pics` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品图片',
  `sale_price` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '销售价格',
  `cost_price` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '成本价格',
  `on_sale_price` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '折扣价格',
  `container_id` bigint NULL DEFAULT NULL COMMENT '货柜ID',
  `container_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '货柜名称',
  `chip_sn` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '芯片sn',
  `chip_imei` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '芯片imei',
  `qr_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '二维码',
  `ordinal` int NULL DEFAULT NULL COMMENT '格子号',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态  (0:未删除;1:已删除;)',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '备注信息',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`order_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 363 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '订单信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_order
-- ----------------------------

-- ----------------------------
-- Table structure for t_payout
-- ----------------------------
DROP TABLE IF EXISTS `t_payout`;
CREATE TABLE `t_payout`  (
  `payout_id` bigint NOT NULL AUTO_INCREMENT COMMENT '提现ID',
  `payout_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '提现流水号',
  `user_id` bigint NOT NULL COMMENT '申请人ID',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '申请人名称',
  `real_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `user_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '申请人类型(00:管理员;01:测试;11:代理商;12:员工;21:顾客;)',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '申请人电话',
  `apply_time` datetime NULL DEFAULT NULL COMMENT '申请时间',
  `apply_status` int NOT NULL DEFAULT 1 COMMENT '申请状态 (1:待审核;2:待转账;3:已驳回;4:提现成功;5:提现失败;6:已关闭)',
  `amount` decimal(10, 4) NULL DEFAULT NULL COMMENT '申请金额',
  `channel` int NULL DEFAULT 1 COMMENT '提现渠道 (1、微信支付; 2、阿里支付)',
  `account` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '提现账户',
  `auditor` bigint NULL DEFAULT NULL COMMENT '审核人ID',
  `audit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核人名称',
  `audit_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `audit_remark` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '审核备注',
  `closed_time` datetime NULL DEFAULT NULL COMMENT '关闭时间',
  `finish_time` datetime NULL DEFAULT NULL COMMENT '完成时间',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态  (0:未删除;1:已删除;)',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '备注信息',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`payout_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '提现信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_payout
-- ----------------------------

-- ----------------------------
-- Table structure for t_refund
-- ----------------------------
DROP TABLE IF EXISTS `t_refund`;
CREATE TABLE `t_refund`  (
  `refund_id` bigint NOT NULL AUTO_INCREMENT COMMENT '退款ID',
  `refund_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '退款流水号',
  `order_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单ID',
  `order_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单流水号',
  `user_id` bigint NULL DEFAULT NULL COMMENT '申请人ID',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '申请人名称',
  `real_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '申请人电话',
  `open_id` varchar(0) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信openid',
  `apply_time` datetime NULL DEFAULT NULL COMMENT '申请时间',
  `apply_status` int NOT NULL DEFAULT 1 COMMENT '申请状态 (1:待审核;2:待退款;3:已驳回;4:退款成功;5:退款失败;6:已关闭)',
  `apply_reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '申请原因',
  `amount` decimal(16, 2) NULL DEFAULT NULL COMMENT '退款金额',
  `auditor` bigint NULL DEFAULT NULL COMMENT '审核人ID',
  `audit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核人名称',
  `audit_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `audit_remark` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '审核备注',
  `closed_time` datetime NULL DEFAULT NULL COMMENT '关闭时间',
  `finish_time` datetime NULL DEFAULT NULL COMMENT '完成时间',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态  (0:未删除;1:已删除;)',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '备注信息',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`refund_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '退款信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_refund
-- ----------------------------

-- ----------------------------
-- Table structure for t_request
-- ----------------------------
DROP TABLE IF EXISTS `t_request`;
CREATE TABLE `t_request`  (
  `request_id` bigint NOT NULL AUTO_INCREMENT COMMENT '请求ID',
  `request_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请求地址',
  `request_type` int NULL DEFAULT NULL COMMENT '请求类型',
  `request_param` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '请求参数',
  `response_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '响应代码',
  `response_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '响应内容',
  `callback_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '回调代码',
  `callback_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '回调内容',
  `status` int NULL DEFAULT 0 COMMENT '处理状态  (0:请求失败;1:请求成功;2:回调成功;)',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态  (0:未删除;1:已删除;)',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '备注信息',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`request_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '微信请求' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_request
-- ----------------------------

-- ----------------------------
-- Table structure for t_site
-- ----------------------------
DROP TABLE IF EXISTS `t_site`;
CREATE TABLE `t_site`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `site_type` int NULL DEFAULT NULL COMMENT '网点类型',
  `site_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '网点名称',
  `site_contacts` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '网点联系人',
  `site_tel` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '网点联系人手机号',
  `province_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省份名称',
  `province_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省份代码',
  `city_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '城市名称',
  `city_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '城市代码',
  `county_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区县名称',
  `county_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区县代码',
  `region` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '网点地址',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '网点详细地址',
  `status` int NULL DEFAULT 0 COMMENT '状态 0-正常 1-禁用',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态 0-未删除 1-已删除',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 47 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '网点表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_site
-- ----------------------------

-- ----------------------------
-- Table structure for t_staff_site
-- ----------------------------
DROP TABLE IF EXISTS `t_staff_site`;
CREATE TABLE `t_staff_site`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `staff_id` int NOT NULL COMMENT '员工主键id',
  `staff_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '员工姓名',
  `site_id` int NOT NULL COMMENT '站点主键id',
  `site_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '站点名称',
  `staff_tel` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '员工手机号',
  `region` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '网点地址',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态 0-未删除 1-已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '员工站点关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_staff_site
-- ----------------------------

-- ----------------------------
-- Table structure for t_trade
-- ----------------------------
DROP TABLE IF EXISTS `t_trade`;
CREATE TABLE `t_trade`  (
  `trade_id` bigint NOT NULL AUTO_INCREMENT COMMENT '交易ID',
  `trade_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '交易流水号',
  `order_id` bigint NULL DEFAULT NULL COMMENT '订单ID',
  `order_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单流水号',
  `trade_type` int NOT NULL DEFAULT 11 COMMENT '交易类型(11:商品购买;12:商品退款;13:钱包充值;13:钱包提现;21:代理费用;22:员工分成;13:产品收益)',
  `amount` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '金额',
  `pay_type` int NULL DEFAULT 0 COMMENT '支付类型 (0:消费;1:收入;)',
  `pay_mode` int NULL DEFAULT 0 COMMENT '支付方式 (0:余额支付;1:微信支付;2:阿里支付;)',
  `pay_time` datetime NULL DEFAULT NULL COMMENT '支付时间',
  `pay_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '第三方支付流水号',
  `user_id` bigint NULL DEFAULT NULL COMMENT '用户ID',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户名称',
  `user_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户类型',
  `nick_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户昵称',
  `real_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户电话',
  `open_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信用户openId',
  `scale_type` int NULL DEFAULT 0 COMMENT '分成方式(0:免费;1:比例分成;2:固定金额;)',
  `scale_amount` decimal(10, 4) NULL DEFAULT 0.0000 COMMENT '分成金额',
  `trade_status` int NULL DEFAULT 1 COMMENT '交易状态 (1:待支付;2:已入账;3:已驳回;4:支付成功;5:支付失败;)',
  `apply_reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '申请原因',
  `apply_time` datetime NULL DEFAULT NULL COMMENT '申请时间',
  `auditor` bigint NULL DEFAULT NULL COMMENT '审核人ID',
  `audit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核人名称',
  `audit_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `audit_remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核备注',
  `del_flag` int NULL DEFAULT 0 COMMENT '删除状态  (0:未删除;1:已删除;)',
  `remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '备注信息',
  `results` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '三方支付响应信息',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '三方请求描述信息',
  `message` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '交易异常信息',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人姓名',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人姓名',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `site_id` bigint NULL DEFAULT NULL COMMENT '网点ID',
  `container_id` bigint NULL DEFAULT NULL COMMENT '货柜ID',
  `product_id` bigint NULL DEFAULT NULL COMMENT '商品ID',
  PRIMARY KEY (`trade_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9038 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '交易信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_trade
-- ----------------------------

-- ----------------------------
-- Table structure for template
-- ----------------------------
DROP TABLE IF EXISTS `template`;
CREATE TABLE `template`  (
  `template_id` bigint NOT NULL AUTO_INCREMENT COMMENT '模板ID',
  `template_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '模板名称',
  `shape_id` bigint NULL DEFAULT NULL COMMENT '货柜外形ID',
  `shape_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '货柜外形名称',
  `nums` int NULL DEFAULT NULL COMMENT '货柜数量',
  `status` int NULL DEFAULT 0 COMMENT '状态(0 正常 1 删除)',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人名称',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人名称',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`template_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '模板表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of template
-- ----------------------------

-- ----------------------------
-- Table structure for template_cell
-- ----------------------------
DROP TABLE IF EXISTS `template_cell`;
CREATE TABLE `template_cell`  (
  `cell_id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `template_id` bigint NULL DEFAULT NULL COMMENT '模板ID',
  `product_id` bigint NULL DEFAULT NULL COMMENT '商品ID',
  `ordinal` int NULL DEFAULT NULL COMMENT '序号',
  `status` int NULL DEFAULT 0 COMMENT '状态(0 正常 1 删除)',
  `creator` bigint NULL DEFAULT NULL COMMENT '创建人ID',
  `create_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人名称',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `updater` bigint NULL DEFAULT NULL COMMENT '修改人ID',
  `update_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人名称',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`cell_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '模板格子' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of template_cell
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
