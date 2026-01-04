import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.statement.Statement;
import org.junit.Test;

/**
 * @author : peter-zhu
 * @date : 2025/1/4 19:30
 * @description : TODO
 **/
public class TestSqlParseEngine {


    String sql="SELECT " +
            " count( 0 )  " +
            "FROM " +
            " ( " +
            " SELECT " +
            "  c.*, " +
            "  cc.cell_status, " +
            "  cc.cell_time, " +
            "  cs.shape_name AS shapeName, " +
            "  t.template_name AS templateName, " +
            "  u.agent_name AS agentName, " +
            "  su.staff_name AS staffName, " +
            "  su.staff_tel AS staffTel, " +
            "  s.id AS site_id, " +
            "  s.site_name AS siteName, " +
            "  s.province_code AS provinceCode, " +
            "  s.province_name AS provinceName, " +
            "  s.city_code AS cityCode, " +
            "  s.city_name AS cityName, " +
            "  s.county_code AS countyCode, " +
            "  s.county_name AS countyName, " +
            "  s.region, " +
            "  s.address, " +
            "  IFNULL( o.total_count, 0 ) AS totalCount, " +
            "  IFNULL( o.total_amount, 0 ) AS totalAmount  " +
            " FROM " +
            "  t_container c " +
            "  INNER JOIN ( " +
            "  SELECT " +
            "   container_id, " +
            "  CASE " +
            "     " +
            "    WHEN sum( `status` ) = 0 THEN " +
            "    0  " +
            "    WHEN sum( `status` ) < count( cell_id ) THEN " +
            "    2 ELSE 1  " +
            "   END cell_status, " +
            " min( status_update_time ) cell_time  " +
            "FROM " +
            " t_container_cell  " +
            "WHERE " +
            " del_flag = 0  " +
            "GROUP BY " +
            " container_id  " +
            " ) cc ON cc.container_id = c.container_id " +
            " LEFT JOIN t_container_shape cs ON c.shape_id = cs.shape_id " +
            " LEFT JOIN template t ON c.template_id = t.template_id " +
            " LEFT JOIN s_agent_user u ON c.agent_id = u.id " +
            " LEFT JOIN t_site s ON c.manager_id = s.id " +
            " LEFT JOIN staff su ON c.staff_id = su.id " +
            " LEFT JOIN ( " +
            " SELECT " +
            "  count(*) AS total_count, " +
            "  IFNULL( sum( actual_amount ), 0 ) AS total_amount, " +
            "  container_id  " +
            " FROM " +
            "  t_order  " +
            " WHERE " +
            "  order_status IN ( 1, 2, 3, 4, 5 )  " +
            " GROUP BY " +
            "  container_id  " +
            " ) o ON c.container_id = o.container_id  " +
            "WHERE " +
            " c.del_flag = 0  " +
            " AND cs.del_flag = 0  " +
            " AND c.belong_id IS NOT NULL  " +
            " AND c.online_status =1  " +
            " AND cc.cell_status = 2  " +
            "ORDER BY " +
            " c.create_time DESC  " +
            " ) tmp_count";

    @Test
    public void test() throws JSQLParserException {
        Statement sqlStatement = CCJSqlParserUtil.parse(sql);
        System.out.println(sqlStatement.toString());

    }
}
