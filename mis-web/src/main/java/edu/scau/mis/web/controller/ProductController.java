package edu.scau.mis.web.controller;

import edu.scau.mis.pos.domain.Category;
import edu.scau.mis.pos.domain.Product;
import edu.scau.mis.pos.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private IProductService productService;

    @GetMapping("/{productId}")
    public Product getById(@PathVariable("productId") Long productId) {
        return productService.getProductById(productId);
    }

    @GetMapping("/listAll")
    public List<Product> listAll() {
        return productService.getAllProducts();
    }

    @PostMapping("/add")
    public Product add(
            @RequestParam("productId") Long productId,
            @RequestParam("productSn") String productSn,
            @RequestParam("productName") String productName,
            @RequestParam("productDescription") String productDescription,
            @RequestParam("price") BigDecimal price,
            @RequestParam("productCategoryId") Long productCategoryId,
            @RequestParam("imageUrl") String imageUrl,
            @RequestParam("detailUrl") String detailUrl
    ) {
        return new Product(
                productId,
                productSn,
                productName,
                productDescription,
                price,
                productCategoryId,
                new Category(1L, 0L, "文具"),   // Category 对象暂时用 null（一般由 service 填充）
                imageUrl,
                detailUrl
        );
    }

    @PutMapping("/update")
    public Product update(@RequestBody Product product) {
        return product;
    }

    @DeleteMapping("/delete/{productId}")
    public HashMap<String, Object> delete(@PathVariable("productId") Long productId) {
        HashMap<String, Object> result = new HashMap<>();
        result.put("data", productId);
        return result;
    }
}