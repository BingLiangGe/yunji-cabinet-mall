package com.yunji.product.bo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductListQueryBO {

    private Long productId;

    private Long agentId;

    private Long belongId;

    private String userType;

    private Integer grantType;

    private Integer accreditStatus;

    private String productName;

    private List<Long> productIds;
}
