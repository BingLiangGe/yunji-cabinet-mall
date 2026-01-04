DROP TABLE IF EXISTS `v3_attr_table`;

DROP TABLE IF EXISTS `v3_attr_values`;

DROP TABLE IF EXISTS `v3_brand_table`;

DROP TABLE IF EXISTS `v3_product_attr`;

DROP TABLE IF EXISTS `v3_unit_table`;


ALTER TABLE `product` DROP COLUMN `brand_id`;
ALTER TABLE `product` DROP COLUMN `unit_id`;

ALTER TABLE `sys_user` DROP COLUMN `belong_id` ;
ALTER TABLE `sys_user` DROP COLUMN `main_account` ;

DROP TABLE IF EXISTS `v3_stock_table`;

DROP TABLE IF EXISTS `v3_storage_ticket`;

DROP TABLE IF EXISTS `v3_storage_records`;

DROP TABLE IF EXISTS `v3_express`;

DROP TABLE IF EXISTS `v3_allocate_ticket`;

DROP TABLE IF EXISTS `v3_allocate_info`;

DROP TABLE IF EXISTS `v3_discard_ticket`;

DROP TABLE IF EXISTS `v3_discard_info`;

DROP TABLE IF EXISTS `v3_stocktake_table`;

DROP TABLE IF EXISTS `v3_stocktake_info`;

DROP TABLE IF EXISTS `v3_shortcut_menu`;

ALTER TABLE `t_order` DROP COLUMN `read_status`;

ALTER TABLE `t_refund` DROP COLUMN `applicant_type`;

DROP TABLE IF EXISTS `v3_repair_ticket`;

DROP TABLE IF EXISTS `v3_repair_info`;

ALTER TABLE `v3_storage_ticket` DROP COLUMN  `express_id`;

ALTER TABLE `v3_storage_ticket` DROP COLUMN  `use_status`;
