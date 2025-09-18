package edu.scau.mis.web.controller;

import edu.scau.mis.common.web.domain.ApiResult;
import edu.scau.mis.common.web.domain.HttpStatus;
import edu.scau.mis.pos.domain.Product;
import edu.scau.mis.pos.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;
@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private IProductService productService;

    @GetMapping("/{productId}")
    public ApiResult<Product> getById(@PathVariable("productId") Long productId){
        Product product = productService.getProductById(productId);
        HttpStatus status = product == null ? HttpStatus.NO_CONTENT : HttpStatus.SUCCESS;
        return product == null ? ApiResult.noContent() : ApiResult.success(product);
    }
    @GetMapping("/getBySn/{productSn}")
    public ApiResult<Product> getBySn(@PathVariable("productSn") String productSn){
        Product product = productService.getProductBySn(productSn);
        return product == null ? ApiResult.noContent() : ApiResult.success(product);
    }

    @GetMapping("/listAll")
    public ApiResult<List<Product>> listAll(){
        List<Product> products = productService.getAllProducts();
        return products == null ? ApiResult.noContent() : ApiResult.success(products);
    }

    @GetMapping("/listByParams")
    public ApiResult<List<Product>> listByParams(Product product){
        List<Product> products = productService.getProducts(product);
        return products.isEmpty() ? ApiResult.noContent() : ApiResult.success(products);
    }


    @PostMapping("/add")
    public ApiResult<Product> add(@RequestBody Product product) {
        int rows = productService.addProduct(product);
        return rows > 0 ? ApiResult.created(product) : ApiResult.fail("添加商品失败");
    }

    @PutMapping("/update")
    public ApiResult<Product> update(@RequestBody Product product) {
        int rows = productService.updateProduct(product);
        return rows > 0 ? ApiResult.success(product) : ApiResult.fail("更新商品失败");
    }

    @DeleteMapping("/{productId}")
    public ApiResult<Long> delete(@PathVariable("productId") Long productId) {
        int rows = productService.deleteProduct(productId);
        return rows > 0 ? ApiResult.success(productId) : ApiResult.noContent();
    }
}
