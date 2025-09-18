package edu.scau.mis.pos.service.impl;

import edu.scau.mis.pos.domain.Category;
import edu.scau.mis.pos.mapper.ICategoryMapper;
import edu.scau.mis.pos.service.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements ICategoryService {
//    public static final List<Category> CATEGORIES = List.of(
//            new Category(1L, 0L, "文具"),
//            new Category(2L, 0L, "日用品")
//    );
    @Autowired
    private ICategoryMapper categoryMapper;

    @Override
    public Category getCategoryById(Long categoryId) {
        return categoryMapper.selectCategoryById(categoryId);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryMapper.selectAllCategoryList();
    }

    @Override
    public int addCategory(Category category) {
        return categoryMapper.insertCategory(category);
    }

    @Override
    public int update(Category category) {
        return categoryMapper.updateCategory(category);
    }

    @Override
    public int deleteCategory(Long categoryId) {
        return categoryMapper.deleteCategoryById(categoryId);
    }
}
