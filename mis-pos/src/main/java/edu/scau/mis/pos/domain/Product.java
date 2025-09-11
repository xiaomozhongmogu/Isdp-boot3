package edu.scau.mis.pos.domain;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private Long productId;
    private String productSn;
    private String productName;
    private String productDescription;
    private BigDecimal price;
    private Long productCategoryId;
    private Category category;
    private String imageUrl;
    private String detailUrl;
}
