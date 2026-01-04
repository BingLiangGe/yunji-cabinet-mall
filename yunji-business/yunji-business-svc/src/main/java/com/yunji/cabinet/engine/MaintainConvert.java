package com.yunji.cabinet.engine;

import com.yunji.cabinet.domain.MaintainDO;
import com.yunji.cabinet.vo.MaintainVO;
import com.yunji.common.utils.bean.BeanUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.engine
 * @Title: MaintainConvert
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-11-02 10:08:15      V1.0        huaaotian       新建类
 */

public class MaintainConvert {

    public static List<MaintainVO> convertVO(List<MaintainDO> maintainList) {
        List<MaintainVO> voList = new ArrayList<>();
        for (MaintainDO maintain : maintainList) {
            MaintainVO vo = new MaintainVO();
            BeanUtils.clone(maintain, vo);
            voList.add(vo);
        }
        return voList;
    }

}