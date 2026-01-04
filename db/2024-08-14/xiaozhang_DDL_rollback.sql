DROP TABLE IF EXISTS `v3_belong`;

ALTER TABLE `sys_user` DROP COLUMN `belong_id`;

ALTER TABLE `sys_role` DROP COLUMN `belong_id`;

ALTER TABLE `s_agent_user` DROP COLUMN `belong_id`;

ALTER TABLE `template` DROP COLUMN `belong_id`;

ALTER TABLE `product_agent` DROP COLUMN `belong_id`;
ALTER TABLE `product_agent` DROP COLUMN `earn_amount`;

ALTER TABLE `t_site` DROP COLUMN `belong_id`;

ALTER TABLE `t_staff_site` DROP COLUMN `belong_id`;

ALTER TABLE `t_container` DROP COLUMN `belong_id`;

ALTER TABLE `t_order` DROP COLUMN `belong_id`;

ALTER TABLE `staff` DROP COLUMN `belong_id`;

ALTER TABLE `t_container_logs` DROP COLUMN `belong_id`;

ALTER TABLE `t_site_audit` DROP COLUMN `belong_id`;