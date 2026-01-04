package com.yunji.product.cache;

import com.yunji.base.context.BaseCache;
import com.yunji.product.dao.IProductDao;
import com.yunji.product.domain.ProductDO;
import com.yunji.product.domain.ProductTypeDO;
import com.yunji.product.service.IProductService;
import com.yunji.product.service.IProductTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class ProductCache {

    // 商品模块
    private static IProductService productService;
    private static IProductTypeService productTypeService;

    @Autowired
    protected void setProductTypeService(IProductTypeService productTypeService) {
        ProductCache.productTypeService = productTypeService;
    }

    @Autowired
    protected void setProductService(IProductService productService) {
        ProductCache.productService = productService;
    }

    public static ProductTypeDO getProductType(Integer productTypeId) {
        return productTypeService.getById(productTypeId);
    }

    public static String getProductTypeName(Integer productTypeId) {
        return Optional.ofNullable(getProductType(productTypeId)).map(ProductTypeDO::getName).orElse(null);
    }

    public static ProductDO getProduct(Long productId) {
        return productService.select(productId);
    }

    public static String getProductName(Long productId) {
        return Optional.ofNullable(getProduct(productId)).map(ProductDO::getProductName).orElse(null);
    }
}
