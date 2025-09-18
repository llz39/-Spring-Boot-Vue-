package com.novel.service;

import com.novel.pojo.Novel;

import java.util.List;

public interface CategoryService {
    List<Novel> getCategory(int categoryId);
}
