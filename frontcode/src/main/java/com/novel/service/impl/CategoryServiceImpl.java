package com.novel.service.impl;

import com.novel.mapper.CategoryMapper;
import com.novel.pojo.Novel;
import com.novel.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public List<Novel> getCategory(int categoryId) {
        return categoryMapper.getCategory(categoryId);
    }
}
