package edu.scau.mis.pos.service.impl;

import edu.scau.mis.pos.domain.Category;
import edu.scau.mis.pos.domain.Product;
import edu.scau.mis.pos.service.IProductService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductServiceImpl implements IProductService {

    public static final List<Product> PRODUCTS = List.of(
            new Product(
                    1L,
                    "P001",
                    "铅笔",
                    "一支木质HB铅笔，适合书写和绘图",
                    new BigDecimal("2.50"),
                    1L,
                    new Category(1L, 0L, "文具"),
                    "https://example.com/images/pencil.jpg",
                    "https://example.com/detail/pencil"
            ),
            new Product(
                    2L,
                    "P002",
                    "牙刷",
                    "软毛牙刷，呵护牙龈",
                    new BigDecimal("8.00"),
                    2L,
                    new Category(2L, 0L, "日用品"),
                    "https://example.com/images/toothbrush.jpg",
                    "https://example.com/detail/toothbrush"
            ),
            new Product(
                    3L,
                    "P003",
                    "笔记本",
                    "A5规格，100页横线笔记本",
                    new BigDecimal("12.00"),
                    1L,
                    new Category(1L, 0L, "文具"),
                    "https://example.com/images/notebook.jpg",
                    "https://example.com/detail/notebook"
            )
    );

    @Override
    public Product getProductById(Long productId) {
        for (Product product : PRODUCTS) {
            if (product.getProductId().equals(productId)) {
                return product;
            }
        }
        return null;
    }

    @Override
    public List<Product> getAllProducts() {
        return PRODUCTS;
    }
}