package com.yunji.cabinet.business;

import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson2.JSONObject;
import com.yunji.cabinet.enums.CabinetEnum;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.constant.CabinetCode;
import com.yunji.common.model.params.CabinetParams;
import com.yunji.common.model.params.CabinetUpgrade;
import com.yunji.common.utils.JsonUtil;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.common.utils.http.HttpUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static com.yunji.common.constant.CabinetCode.CABINET_OPERATE;
import static com.yunji.common.constant.CacheCode.CONTAINER_LOCK;
import static com.yunji.common.constant.CacheCode.CONTAINER_UNLOCK;
import static com.yunji.common.constant.Constants.STR_NULL;
import static com.yunji.common.constant.HTTPStatus.SUCCESS;

/**
 * @Project yunji-cabinet-mall
 * @Package com.yunji.netty.business
 * @FileName HardwareBusiness.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * @Company com
 * @Version 1.0
 * @Since JDK1.8.0_201
 * @CreateTime 2024-06-09 15:39:12
 * @Description 硬件交互业务处理
 * @Modification History
 * Author					History Time			Version			Description
 * -------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-06-09 15:39:12		1.0				1.0
 */
@Component
public class HardwareInteract extends BaseBusiness {
    private static final String OPEN_FAILURE = "打开货柜失败";

    @Value("${proxy.gateway.cabinet:''}")
    private String cabinet;

    @Value("${proxy.gateway.status:''}")
    private String statusUrl;

    @Value("${proxy.gateway.statusList:''}")
    private String statusListUrl;

    /**
     * @param chip 货柜芯片
     * @param nums 货柜格子
     * @Title openCell
     * @Desc 开柜处理
     * @Date 2024-06-12 14:47:42.265
     */
    public void openCell(String chip, int... nums) {
        StringBuilder build = new StringBuilder();
        for (int num : nums) {
            build.append(num);
            build.append(",");
        }
        String ordinals = build.substring(0, build.length() - 1);
        CabinetParams params = new CabinetParams();
        String key = CABINET_OPERATE + chip;
        redisCache.set(key, ordinals);
        params.setChip(chip);
        params.setCode(CabinetEnum.OPERATE.getCode());
        interact(params);
    }

    /**
     * @param chip 芯片代码
     * @param nums 货柜格子数组
     * @Title testCabinet
     * @Intro 测试货柜开柜
     * @Date 2024-06-09 15:40:36.513
     */
    public void testCabinet(String chip, int... nums) {
        Assert.isTrue((BeanUtils.isNotNull(chip) && BeanUtils.isNotNull(nums)), OPEN_FAILURE);
        logs.info("【硬件交互-测试】芯片信息:{}", chip);
        String openedKey = CONTAINER_UNLOCK + chip;
        String closedKey = CONTAINER_LOCK + chip;
        logs.info("【硬件交互-测试】货柜缓存{}", openedKey);
        String openedCache = Boolean.TRUE.equals(redisCache.hasKey(openedKey)) ? redisCache.get(openedKey) : STR_NULL;
        String closedCache = Boolean.TRUE.equals(redisCache.hasKey(closedKey)) ? redisCache.get(closedKey) : STR_NULL;
        logs.info("【硬件交互-测试】开柜格子:{}, 当前柜子:{}", openedCache, closedCache);
        StringBuilder openedBuild = new StringBuilder(openedCache);
        StringBuilder closedBuild = new StringBuilder(closedCache);
        for (int num : nums) {
            String cell = num + ",";
            if (!openedCache.contains(cell)) {
                openedBuild.append(cell);
            }
            if (!closedCache.contains(cell)) {
                closedBuild.append(cell);
            }
        }
        logs.info("【硬件交互-测试】开柜格子:{}, 当前柜子:{}", openedCache, closedCache);
        redisCache.set(openedKey, openedBuild.toString());
        redisCache.set(closedKey, closedBuild.toString());

        logs.info("【硬件交互-测试】{}开始开柜", chip);
        openCell(chip, nums);
        logs.info("【硬件交互-测试】{}完成开柜", chip);
    }

    /**
     * @param chip 货柜芯片
     * @param nums 货柜格子数组
     * @Title supplyCabinet
     * @Desc 货柜补货
     * @Date 2024-06-12 15:07:31.634
     */
    public void supplyCabinet(String chip, Integer... nums) {
        Assert.isTrue((BeanUtils.isNotNull(chip) && BeanUtils.isNotNull(nums)), OPEN_FAILURE);
        logs.info("【硬件交互-补货】芯片信息:{}", chip);
        String openedKey = CONTAINER_UNLOCK + chip;
        String closedKey = CONTAINER_LOCK + chip;
        logs.info("【硬件交互-补货】货柜缓存:{}", openedKey);
        String openedCache = Boolean.TRUE.equals(redisCache.hasKey(openedKey)) ? redisCache.get(openedKey) : STR_NULL;
        String closedCache = Boolean.TRUE.equals(redisCache.hasKey(closedKey)) ? redisCache.get(closedKey) : STR_NULL;
        logs.info("【硬件交互-补货】开柜格子:{}, 当前柜子:{}", openedCache, closedCache);
        StringBuilder openedBuild = new StringBuilder(openedCache);
        StringBuilder closedBuild = new StringBuilder(closedCache);
        int[] ordinals = new int[nums.length];
        for (int i = 0, len = nums.length; i < len; i++) {
            String cell = nums[i] + ",";
            ordinals[i] = nums[i];
            if (!openedCache.contains(cell)) {
                openedBuild.append(cell);
            }
            if (!closedCache.contains(cell)) {
                closedBuild.append(cell);
            }
        }
        logs.info("【硬件交互-补货】开柜格子:{}, 当前柜子:{}", openedCache, closedCache);
        redisCache.set(openedKey, openedBuild.toString());
        redisCache.set(closedKey, closedBuild.toString());
        logs.info("【硬件交互-补货】{}开始开柜", chip);
        openCell(chip, ordinals);
        logs.info("【硬件交互-补货】{}完成开柜", chip);
    }

    /**
     * @param chip 芯片码
     * @param nums 数量
     * @Title gCabinet
     * @Desc 直接取出 不需要校验关柜们
     * @Date 2024-11-23 09:22:00.379
     */
    public void takeOutCabinet(String chip, Integer... nums) {
        Assert.isTrue((BeanUtils.isNotNull(chip) && BeanUtils.isNotNull(nums)), OPEN_FAILURE);

        int[] ordinals = new int[nums.length];
        for (int i = 0, len = nums.length; i < len; i++) {
            ordinals[i] = nums[i];
        }
        logs.info("【硬件交互-补货】{}开始开柜", chip);
        openCell(chip, ordinals);
        logs.info("【硬件交互-补货】{}完成开柜", chip);
    }

    /**
     * @param chip    货柜芯片
     * @param ordinal 货柜格子
     * @Title againCabinet
     * @Desc 订单重新开柜
     * @Date 2024-07-22 10:57:05.534
     */
    public void againCabinet(String chip, Integer ordinal) {
        Assert.isTrue((BeanUtils.isNotNull(chip) && BeanUtils.isNotNull(ordinal)), OPEN_FAILURE);
        logs.info("【硬件交互-订单重新开柜】{}开始开柜", chip);
        openCell(chip, ordinal);
        logs.info("【硬件交互-订单重新开柜】{}完成开柜", chip);
    }

    /**
     * @param chip 芯片代码
     * @Title online
     * @Desc 检查货柜是否在线
     * @Date 2024-08-13 18:11:11.383
     * @Return boolean 是否在线
     */
//    public boolean online(String chip) {
//        return redisCache.hasKey((CabinetCode.CABINET_ALIVE + chip));
//    }

    /**
     * @param chip 芯片信息
     * @Title checked
     * @Desc 检查货柜通讯状态
     * @Date 2024-08-24 15:19:08.116
     */
    public void checked(String chip) {
        logs.info("【智能柜固件检查】芯片信息:{}", chip);
        CabinetParams params = new CabinetParams();
        params.setChip(chip);
        params.setCode(CabinetEnum.CHECKED.getCode());
        interact(params);
    }

    /**
     * @param chip 芯片信息
     * @Title version
     * @Intro 查询硬件版本
     * @Date 2024-06-09 15:51:35.609
     */
    public void version(String chip) {
        logs.info("【智能柜固件版本】芯片信息:{}", chip);
        Assert.isTrue(BeanUtils.isNotNull(chip), "查询固件版本失败");
        CabinetParams params = new CabinetParams();
        params.setChip(chip);
        params.setCode(CabinetEnum.VERSION.getCode());
        interact(params);
    }

    public void rssi(String chip){
        logs.info("【智能柜信号强度】芯片信息:{}", chip);
        Assert.isTrue(BeanUtils.isNotNull(chip), "查询信号强度失败");
        CabinetParams params = new CabinetParams();
        params.setChip(chip);
        params.setCode(CabinetEnum.RSSI.getCode());
        interact(params);
    }

    /**
     * @param upgrade 升级信息
     * @Title upgrade
     * @Desc 货柜固件审计
     * @Date 2024-08-24 15:20:19.306
     */
    public boolean upgrade(CabinetUpgrade upgrade) {
        String chip = upgrade.getChip();
        logs.info("【智能柜固件升级】芯片信息:{}", chip);
        Assert.isTrue(BeanUtils.isNotNull(chip), "固件升级失败");

        String key = CabinetCode.CABINET_UPGRADE + chip;
        Assert.isTrue(!redisCache.hasKey(key), "正在升级中");
        redisCache.setHash(key,"fileId", upgrade.getFileId());
        redisCache.setHash(key,"version", upgrade.getVersion());
        redisCache.setHash(key,"infoId", upgrade.getInfoId());
        redisCache.setHash(key,"progress", -1);
        if (!cabinetStatus(upgrade.getChip())) {return true;}
        CabinetParams params = new CabinetParams();
        params.setChip(chip);
        params.setCode(CabinetEnum.UPGRADE.getCode());
        return interact(params);
    }

    /**
     * @param params 交互参数
     * @Title interact
     * @Desc 智能柜应用交互
     * @Date 2024-08-24 15:21:31.169
     */
    private boolean interact(CabinetParams params) {
        String result = HttpUtils.json(cabinet, JSONObject.toJSONString(params));
        logs.info("【智能柜固件交互】响应结果:{}", result);
        JSONObject json = JSONObject.parseObject(result);
        return (BeanUtils.isNotNull(json) && Objects.equals(SUCCESS, json.get("status")));
    }

    public boolean cabinetStatus(String imei) {
        String s = HttpUtil.get(statusUrl + '/' + imei);
        return Boolean.parseBoolean(s);
    }

    public Object cabinetStatusList() {
        return HttpUtil.get(statusListUrl);
    }
}