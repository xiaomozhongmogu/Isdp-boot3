package edu.scau.mis.pos.service.impl;

import edu.scau.mis.pos.domain.Category;
import edu.scau.mis.pos.service.ICategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements ICategoryService {
    public static final List<Category> CATEGORIES = List.of(
            new Category(1L, 0L, "文具"),
            new Category(2L, 0L, "日用品")
    );

    @Override
    public Category getCategoryById(Long categoryId) {
        for (Category category : CATEGORIES) {
            if (category.getCategoryId().equals(categoryId)) {
                return category;
            }
        }
        return null;
    }

    @Override
    public List<Category> getAllCategories() {
        return CATEGORIES;
    }
}
