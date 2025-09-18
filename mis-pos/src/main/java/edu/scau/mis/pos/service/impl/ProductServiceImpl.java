package edu.scau.mis.pos.service.impl;

import edu.scau.mis.pos.domain.Product;
import edu.scau.mis.pos.mapper.IProductMapper;
import edu.scau.mis.pos.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements IProductService {

    @Autowired
    private IProductMapper productMapper;

    @Override
    public Product getProductById(Long productId) {
        return productMapper.selectProductById(productId);
    }

    @Override
    public Product getProductBySn(String productSn) {
        return productMapper.selectProductBySn(productSn);
    }

    @Override
    public List<Product> getAllProducts() {

        return productMapper.selectAllProductList();
    }

    @Override
    public List<Product> getProducts(Product product) {
        return productMapper.selectProductList(product);
    }

    @Override
    public int addProduct(Product product) {
        return productMapper.insertProduct(product);
    }

    @Override
    public int updateProduct(Product product) {
        return productMapper.updateProduct(product);
    }

    @Override
    public int deleteProduct(Long productId) {
        return productMapper.deleteProductById(productId);
    }
}
