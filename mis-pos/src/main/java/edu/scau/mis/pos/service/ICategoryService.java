package edu.scau.mis.pos.service;

import edu.scau.mis.pos.domain.Category;

import java.util.List;


public interface ICategoryService {
    Category getCategoryById(Long categoryId);

    List<Category> getAllCategories();
}
