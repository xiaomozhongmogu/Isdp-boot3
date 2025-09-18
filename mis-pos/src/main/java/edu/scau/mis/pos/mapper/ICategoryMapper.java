package edu.scau.mis.pos.mapper;

import edu.scau.mis.pos.domain.Category;

import java.util.List;


public interface ICategoryMapper {

    Category selectCategoryById(Long categoryId);

    List<Category> selectAllCategoryList();

    int insertCategory(Category category);

    int updateCategory(Category category);

    int deleteCategoryById(Long categoryId);
}
