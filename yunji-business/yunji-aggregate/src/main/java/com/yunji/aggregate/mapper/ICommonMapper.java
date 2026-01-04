package com.yunji.aggregate.mapper;

import com.yunji.common.model.domain.StaffDO;
import org.apache.ibatis.annotations.Select;

/**
 * @author : peter-zhu
 * @date : 2024/12/19 17:00
 * @description : TODO
 **/
public interface ICommonMapper {
    @Select("select * from staff where id= #{staffId} ")
    StaffDO getStaff(Long staffId);

    @Select("select belong_name from v3_belong where belong_id = #{belongId} ")
    String getBelongName(Long belongId);

    @Select("select name from product_type where id = #{productTypeId} ")
    String getProductTypeName(Integer productTypeId);
}
