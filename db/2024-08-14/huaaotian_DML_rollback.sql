UPDATE t_refund t LEFT JOIN t_refund_v3_backup rtable ON r.refund_id = rtable.refund_id SET r.applicant_type = rtable.applicant_type WHERE r.del_flag = 0;

DELETE FROM v3_stock_table WHERE remarks = '数据迁移';