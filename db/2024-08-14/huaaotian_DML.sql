CREATE TABLE t_refund_v3_backup AS SELECT * FROM t_refund;
INSERT INTO `t_refund` (`applicant_type`) VALUES ('21');

INSERT INTO v3_stock_table
(belong_id,product_id,all_stock,frozen_stock,warm_value,remarks,creator,create_name,create_time)(
    SELECT
		con.belong_id,
		cel.product_id,
		IFNULL(COUNT(*),0),
		IFNULL(COUNT(*),0),
		'20',
		'数据迁移',
		'1',
		'云集互联',
		NOW()
	FROM
	  t_container_cell cel
	LEFT JOIN t_container con ON con.container_id = cel.container_id
	WHERE
	  con.del_flag = 0
	  AND cel.del_flag = 0
	  AND cel.status = 1
      GROUP BY con.belong_id , cel.product_id
)
