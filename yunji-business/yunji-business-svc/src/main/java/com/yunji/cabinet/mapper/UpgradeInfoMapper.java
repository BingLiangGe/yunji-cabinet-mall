package com.yunji.cabinet.mapper;

import com.github.yulichang.base.MPJBaseMapper;
import com.yunji.cabinet.domain.UpgradeInfoDO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface UpgradeInfoMapper extends MPJBaseMapper<UpgradeInfoDO> {
    @Select("<script> SELECT chip_imei  FROM `tt_tc_upgrade_info` WHERE info_status in(0,2) and task_code = #{taskCode}</script>")
    List<String> unFinishImeiList(@Param("taskCode") String taskCode);
}
