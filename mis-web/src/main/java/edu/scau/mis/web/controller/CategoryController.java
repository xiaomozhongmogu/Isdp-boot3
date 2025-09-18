package edu.scau.mis.web.controller;

import edu.scau.mis.common.web.domain.ApiResult;
import edu.scau.mis.pos.domain.Category;
import edu.scau.mis.pos.service.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private ICategoryService categoryService;

    @GetMapping("/{categoryId}")
    public ApiResult<Category> getById(@PathVariable("categoryId") Long categoryId) {
        Category category = categoryService.getCategoryById(categoryId);
        return category == null ? ApiResult.noContent() : ApiResult.success(category);
    }

    @GetMapping("/listAll")
    public ApiResult<List<Category>> listAll() {
        List<Category> categories = categoryService.getAllCategories();
        return categories == null ? ApiResult.noContent() : ApiResult.success(categories);
    }

    @PostMapping("/add")
    public ApiResult<Category> add(
            @RequestParam("categoryId") Long categoryId,
            @RequestParam("categoryName") String categoryName )
    {
        Category category = new Category(categoryId, 0L, categoryName);
        int rows = categoryService.addCategory(category);
        return rows > 0 ? ApiResult.created(category) : ApiResult.fail("添加类别失败");
//        return new Category(categoryId, 0L, categoryName);
    }


    @PutMapping("/update")
    public ApiResult<Category> update(@RequestBody Category category)
    {
        int rows = categoryService.update(category);
        return rows > 0 ? ApiResult.created(category) : ApiResult.fail("更新类别失败");
//        return category;
    }

    @DeleteMapping("/delete/{categoryId}")
    public ApiResult<Integer> delete(@PathVariable("categoryId") Long categoryId) {
        int rows = categoryService.deleteCategory(categoryId);
        return rows > 0 ? ApiResult.success(rows) : ApiResult.noContent();
    }
}
