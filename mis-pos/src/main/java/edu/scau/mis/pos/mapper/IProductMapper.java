package edu.scau.mis.pos.mapper;

import edu.scau.mis.pos.domain.Product;

import java.util.List;


public interface IProductMapper {

    Product selectProductById(Long productId);


    Product selectProductBySn(String productSn);


    List<Product> selectProductList(Product product);


    List<Product> selectAllProductList();


    int insertProduct(Product product);


    int updateProduct(Product product);


    int deleteProductById(Long productId);
}
