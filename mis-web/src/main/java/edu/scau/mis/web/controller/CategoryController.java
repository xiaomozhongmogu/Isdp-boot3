package edu.scau.mis.web.controller;

import edu.scau.mis.pos.domain.Category;
import edu.scau.mis.pos.service.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private ICategoryService categoryService;

    @GetMapping("/{categoryId}")
    public Category getById(@PathVariable("categoryId") Long categoryId) {
        return categoryService.getCategoryById(categoryId);
    }

    @GetMapping("/listAll")
    public List<Category> listAll()
    {
        return categoryService.getAllCategories();
    }

    @PostMapping("/add")
    public Category add(
            @RequestParam("categoryId") Long categoryId,
            @RequestParam("categoryName") String categoryName )
    {
        return new Category(categoryId,0L,categoryName);
    }

    @PutMapping("/update")
    public Category update(@RequestBody Category category)
    {
        return category;
    }

    @DeleteMapping("/delete/{categoryId}")
    public HashMap<String, Object> delete(@PathVariable("categoryId") Long categoryId)
    {
        HashMap<String, Object> result = new HashMap<>();
        result.put("data", categoryId);
        return result;
    }
}