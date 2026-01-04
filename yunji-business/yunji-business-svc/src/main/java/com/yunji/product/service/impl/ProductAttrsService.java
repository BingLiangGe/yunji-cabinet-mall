package com.yunji.product.service.impl;

import com.yunji.product.bo.ProductAttrsListQueryBO;
import com.yunji.product.dao.IProductAttrsDao;
import com.yunji.product.domain.ProductAttrDO;
import com.yunji.product.service.IProductAttrsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.product.service.impl
 * @Title: ProductAttrsService
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-08-15 10:29:42      V1.0        huaaotian       新建类
 */
@Service
public class ProductAttrsService implements IProductAttrsService {

    @Resource
    IProductAttrsDao productAttrsDao;

    @Override
    public boolean create(ProductAttrDO productAttr) {
        productAttr.setBindId(null);
        return productAttrsDao.save(productAttr);
    }

    @Override
    public List<ProductAttrDO> search(ProductAttrsListQueryBO bo) {
        return productAttrsDao.search(bo);
    }

    @Override
    public int statsOfProductAttr(Long... ids) {
        return productAttrsDao.statsOfProductAttr(ids);
    }

    @Override
    public void deleteByProductIds(Long... ids) {
        productAttrsDao.deleteByProductIds(ids);
    }

}