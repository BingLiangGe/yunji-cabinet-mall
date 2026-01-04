package com.yunji.storage.service;

import com.yunji.storage.domain.ExpressDO;


/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.storage.service
 * @Title: IExpressService
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-08-19 14:36:24      V1.0        huaaotian       新建类
 */

public interface IExpressService {

    boolean create(ExpressDO express);

    boolean update(ExpressDO express);

    ExpressDO select(Long expressId);
}