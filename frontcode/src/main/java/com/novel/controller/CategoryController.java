package com.novel.controller;


import com.novel.pojo.Novel;
import com.novel.pojo.Result;
import com.novel.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/{categoryId}")
    public Result<List<Novel>> getCategory(@PathVariable int categoryId) {
        return Result.success(categoryService.getCategory(categoryId));
    }
}
