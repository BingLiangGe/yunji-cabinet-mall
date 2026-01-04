package com.yunji.aggregate.cache;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.yunji.aggregate.mapper.ICommonMapper;
import com.yunji.common.model.domain.StaffDO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * @author : peter-zhu
 * @date : 2024/12/20 09:44
 * @description : TODO
 **/
@Component
public class AggregateCache {

    private static ICommonMapper commonMapper;
    @Autowired
    protected void setCommonMapper(ICommonMapper commonMapper) {
        AggregateCache.commonMapper = commonMapper;
    }

    private static Cache<Long, StaffDO> staffCache = CacheBuilder.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES)
            .build();

    private static Cache<Long, String> belongNameCache = CacheBuilder.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES)
            .build();

    private static final Cache<Integer, String> productTypeNameCache = CacheBuilder.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES)
            .build();



    public static StaffDO getStaff(Long staffId) {
        if (staffId == null)
            return null;
        StaffDO ifPresent = staffCache.getIfPresent(staffId);
        if (ifPresent == null) {
            StaffDO staff = commonMapper.getStaff(staffId);
            staffCache.put(staffId, staff);
            return staff;
        }
        return ifPresent;
    }

    public static String getBelongName(Long belongId) {
        if (belongId == null)
            return null;
        String ifPresent = belongNameCache.getIfPresent(belongId);
        if (ifPresent == null) {
           String belongName = commonMapper.getBelongName(belongId);
            belongNameCache.put(belongId, belongName);
            return belongName;
        }
        return ifPresent;
    }

    public static String getProductTypeName(Integer productTypeId) {
        if (productTypeId == null)
            return null;
        String ifPresent = productTypeNameCache.getIfPresent(productTypeId);
        if (ifPresent == null) {
            String productTypeName = commonMapper.getProductTypeName(productTypeId);
            productTypeNameCache.put(productTypeId, productTypeName);
            return productTypeName;
        }
        return ifPresent;
    }

}
