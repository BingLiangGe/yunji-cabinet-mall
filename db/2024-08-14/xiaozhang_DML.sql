INSERT INTO `v3_belong` (`belong_id`, `belong_name`, `belong_type`, `parent_id`) VALUES (1, '平台', '00', 1);
UPDATE sys_user SET  belong_id = 1 WHERE user_id = 2;
UPDATE sys_user SET  belong_id = 1 ,main_account = 1 WHERE  user_id = 1;

INSERT INTO v3_belong (belong_name, belong_type, agent_mode, agent_id, scale_type, scale_ratio, deduct_ratio, user_id, earn_amount, cash_amount, remain_amount, frozen_amount, refund_amount, remarks, del_flag) (SELECT a.agent_name, '11', a.cooperate_way, a.id, 1, a.agent_scale, a.platform_scale, u.user_id, u.earn_amount, u.cash_amount, u.remain_amount, u.frozen_amount, u.refund_amount, '数据迁移',a.del_flag FROM s_agent_user a LEFT JOIN sys_user u ON a.agent_id = u.user_id);

UPDATE v3_belong SET parent_id = belong_id WHERE belong_type = '11' AND parent_id IS NULL AND remarks = '数据迁移';

INSERT INTO v3_belong ( belong_name, belong_type, site_id, scale_type,scale_ratio, user_id, earn_amount, cash_amount, remain_amount, frozen_amount, refund_amount, remarks,del_flag ) (SELECT s.site_name, '13', s.id, m.scale_type, m.scale, u.user_id, u.earn_amount, u.cash_amount, u.remain_amount, u.frozen_amount, u.refund_amount, '数据迁移',s.del_flag FROM t_site s LEFT JOIN t_manager_site ms ON s.id = ms.site_id LEFT JOIN t_manager m ON ms.manager_id = m.manager_id LEFT JOIN sys_user u ON ms.manager_id = u.user_id);

UPDATE v3_belong b LEFT JOIN (SELECT b.belong_id AS belong_id, b1.agent_id AS agent_id, b1.belong_id AS parent_id FROM v3_belong b LEFT JOIN t_manager m ON b.user_id = m.manager_id LEFT JOIN v3_belong b1 ON b1.user_id = m.agent_id WHERE b.belong_type = '13' AND b.remarks = '数据迁移') t ON b.belong_id = t.belong_id SET b.agent_id = t.agent_id, b.parent_id = t.parent_id WHERE b.belong_type = '13' AND b.remarks = '数据迁移';

CREATE TABLE sys_user_v3_backup AS SELECT * FROM sys_user;
UPDATE sys_user u LEFT JOIN v3_belong b ON u.user_id = b.user_id SET u.belong_id = b.belong_id ,u.main_account=1 WHERE b.belong_id IS NOT NULL;

CREATE TABLE template_v3_backup AS SELECT * FROM template;
UPDATE template t LEFT JOIN v3_belong b on t.user_type = b.belong_type SET t.belong_id = b.belong_id  WHERE t.user_type = '00';
UPDATE template t LEFT JOIN v3_belong b on t.agent_id = b.user_id SET t.belong_id = b.belong_id WHERE t.user_type = '11';
UPDATE template t LEFT JOIN v3_belong b on t.manager_id = b.user_id SET t.belong_id = b.belong_id WHERE t.user_type = '13';
update template t LEFT JOIN v3_belong b on t.belong_id = b.belong_id SET t.agent_id = b.agent_id, t.manager_id = b.site_id;

CREATE TABLE product_agent_v3_backup AS SELECT * FROM product_agent;
UPDATE product_agent pa LEFT JOIN v3_belong b on pa.agent_id = b.user_id SET pa.belong_id = b.belong_id,pa.agent_id = b.agent_id WHERE pa.user_type = '11';
UPDATE product_agent pa LEFT JOIN v3_belong b on pa.manager_id = b.user_id SET pa.belong_id = b.belong_id,pa.manager_id = b.site_id WHERE pa.user_type = '13';

INSERT INTO product_agent(user_type, belong_id, product_id, price, cost_price, discount_price) SELECT '00', 1, id, price, cost_price, discount_price FROM product WHERE del_flag = 0;

CREATE TABLE s_agent_user_v3_backup AS SELECT * FROM s_agent_user;
UPDATE s_agent_user au LEFT JOIN v3_belong b ON au.agent_id = b.user_id SET au.belong_id = b.belong_id WHERE b.belong_id IS NOT NULL;

CREATE TABLE t_site_v3_backup AS SELECT * FROM t_site;
UPDATE t_site s LEFT JOIN v3_belong b ON s.id = b.site_id  SET s.belong_id = b.belong_id WHERE b.belong_id IS NOT NULL;

CREATE TABLE t_staff_site_v3_backup AS SELECT * FROM t_staff_site;
UPDATE t_staff_site ss LEFT JOIN t_site s ON ss.site_id = s.id SET ss.belong_id = s.belong_id;

CREATE TABLE t_container_v3_backup AS SELECT * FROM t_container;
UPDATE t_container c LEFT JOIN v3_belong b ON c.manager_id = b.user_id SET c.belong_id = b.belong_id, c.agent_id = b.agent_id, c.manager_id = b.site_id WHERE c.manager_id IS NOT NULL;

CREATE TABLE t_order_v3_backup AS SELECT * FROM t_order;
UPDATE t_order o LEFT JOIN v3_belong b ON o.site_id = b.site_id SET o.belong_id = b.belong_id, o.agent_id = b.agent_id, o.manager_id = b.site_id WHERE o.site_id is not NULL;

CREATE TABLE staff_v3_backup AS SELECT * FROM staff;
UPDATE staff s LEFT JOIN v3_belong b ON s.manager_id = b.user_id SET s.belong_id = b.belong_id, s.agent_id = b.agent_id, s.manager_id = b.site_id  WHERE b.del_flag = 0;

CREATE TABLE t_container_logs_v3_backup AS SELECT * FROM t_container_logs;
UPDATE t_container_logs cl LEFT JOIN v3_belong b ON cl.manager_id = b.user_id SET cl.belong_id = b.belong_id, cl.agent_id = b.agent_id, cl.manager_id = b.site_id  WHERE b.site_id IS NOT NULL;

CREATE TABLE t_payout_v3_backup AS SELECT * FROM t_payout;
UPDATE t_payout p LEFT JOIN sys_user u ON p.user_id = u.user_id SET p.belong_id = u.belong_id WHERE p.del_flag = 0;

CREATE TABLE t_payout_person_v3_backup AS SELECT * FROM t_payout_person;
UPDATE t_payout_person pp LEFT JOIN sys_user u ON pp.user_id = u.user_id SET pp.belong_id = u.belong_id WHERE pp.del_flag = 0;

CREATE TABLE t_site_audit_v3_backup AS SELECT * FROM t_site_audit;
UPDATE t_site_audit sa LEFT JOIN v3_belong b ON sa.site_id = b.site_id SET sa.belong_id = b.belong_id,sa.agent_id = b.agent_id WHERE sa.del_flag = 0;
