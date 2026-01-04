DELETE FROM v3_belong WHERE belong_id = 1;

DELETE FROM v3_belong WHERE belong_type = '11' AND remarks = '数据迁移';

DELETE FROM v3_belong WHERE belong_type = '13' AND remarks = '数据迁移';

UPDATE sys_user u LEFT JOIN sys_user_v3_backup btable ON u.user_id = btable.user_id SET u.main_account = btable.main_account, u.belong_id = btable.belong_id;

UPDATE template t LEFT JOIN template_v3_backup btable on t.template_id = btable.template_id SET t.belong_id = btable.belong_id  WHERE t.user_type = '00';
UPDATE template t LEFT JOIN template_v3_backup btable on t.template_id = btable.template_id SET t.belong_id = btable.belong_id WHERE t.user_type = '11';
UPDATE template t LEFT JOIN template_v3_backup btable on t.template_id = btable.template_id SET t.belong_id = btable.belong_id WHERE t.user_type = '13';

UPDATE product_agent pa LEFT JOIN product_agent_v3_backup btable on pa.id = btable.id SET pa.belong_id = btable.belong_id,pa.agent_id = btable.agent_id WHERE pa.user_type = '11';
UPDATE product_agent pa LEFT JOIN product_agent_v3_backup btable on pa.id = btable.id SET pa.belong_id = btable.belong_id,pa.manager_id = btable.manager_id WHERE pa.user_type = '13';
DELETE FROM product_agent WHERE belong_id = 1;

UPDATE s_agent_user au LEFT JOIN s_agent_user_v3_backup btable ON au.id = btable.id SET au.belong_id = btable.belong_id;

UPDATE t_site s LEFT JOIN t_site_v3_backup btable ON s.id = btable.id SET s.belong_id = btable.belong_id;

UPDATE t_staff_site ss LEFT JOIN t_staff_site_v3_backup btable ON ss.id = btable.id SET ss.belong_id = btable.belong_id;

UPDATE t_container c LEFT JOIN t_container_v3_backup btable ON c.container_id = btable.container_id SET c.belong_id = btable.belong_id,c.agent_id = btable.agent_id, c.manager_id = btable.manager_id WHERE c.manager_id IS NOT NULL;

UPDATE t_order o LEFT JOIN t_order_v3_backup otable ON o.order_id = otable.order_id SET o.belong_id = otable.belong_id;

UPDATE staff s LEFT JOIN staff_v3_backup otable ON s.id = otable.id SET s.belong_id = otable.belong_id,s.agent_id = otable.agent_id, s.manager_id=otable.manager_id;

UPDATE t_container_logs cl LEFT JOIN t_container_logs_v3_backup otable ON cl.operate_id = otable.operate_id SET cl.belong_id = otable.belong_id,cl.agent_id = otable.agent_id, cl.site_id=otable.site_id, cl.manager_id=otable.manager_id WHERE otable.manager_id IS NOT NULL;

UPDATE t_payout p LEFT JOIN t_payout_v3_backup ptable ON p.payout_id = ptable.payout_id SET p.belong_id = ptable.belong_id WHERE p.del_flag = 0;

UPDATE t_payout_person pp LEFT JOIN t_payout_person_v3_backup ptable ON pp.person_id = ptable.person_id SET pp.belong_id = ptable.belong_id WHERE pp.del_flag = 0;

UPDATE t_site_audit sa LEFT JOIN t_site_audit_v3_backup satable ON sa.audit_id = satable.audit_id SET sa.belong_id = satable.belong_id, sa.agent_id = satable.agent_id WHERE sa.del_flag = 0;