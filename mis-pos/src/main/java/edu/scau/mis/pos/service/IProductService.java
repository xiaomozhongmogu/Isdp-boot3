package edu.scau.mis.pos.service;

import edu.scau.mis.pos.domain.Product;

import java.util.List;

public interface IProductService {

    Product getProductById(Long productId);

    List<Product> getAllProducts();
}
