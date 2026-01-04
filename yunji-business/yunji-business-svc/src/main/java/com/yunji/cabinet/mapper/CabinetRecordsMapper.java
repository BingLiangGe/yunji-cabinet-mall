package com.yunji.cabinet.mapper;

import com.github.yulichang.base.MPJBaseMapper;
import com.yunji.cabinet.domain.CabinetRecordsDO;
import com.yunji.cabinet.params.CabinetRecordsParam;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.mapper
 * @FileName CabinetRecordsMapper.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-03-30 19:50:14
 * @Description 操作日志记录数据交互
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * ·XiaoZhang				2024-03-30 19:50:14		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
public interface CabinetRecordsMapper extends MPJBaseMapper<CabinetRecordsDO> {

    /**
     * @param param 过滤信息
     * @Title searchTableField
     * @Desc 匹配表字段信息
     * @Date 2024-09-09 14:56:41.314
     * @Return List<String> 匹配结果
     */
    @Select(" <script>    SELECT" +
            "        DISTINCT ${param.searchFiled}" +
            "        FROM" +
            "        t_container_logs cl LEFT JOIN v3_belong b on cl.belong_id = b.belong_id" +
            "        <where>" +
            "            <if test=\"param.containerName != null\">AND cl.container_name LIKE concat('%',#{param.containerName},'%')" +
            "            </if>" +
            "            <if test=\"param.userName != null\">AND cl.user_name LIKE concat('%',#{param.userName},'%')</if>" +
            "            <if test=\"param.siteName != null\">AND cl.site_name LIKE concat('%',#{param.siteName},'%')</if>" +
            "            <if test=\"param.belongId != null\">AND b.belong_id = #{param.belongId}</if>" +
            "            <if test=\"param.parentId != null\">AND b.parent_id = #{param.parentId}</if>" +
            "        </where>  </script>")
    List<String> searchTableField(@Param("param") CabinetRecordsParam param);
}
