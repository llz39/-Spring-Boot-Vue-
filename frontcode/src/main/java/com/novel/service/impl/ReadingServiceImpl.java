package com.novel.service.impl;

import com.novel.mapper.ReadingHistoryMapper;
import com.novel.pojo.Novel;
import com.novel.service.ReadingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;


@Service
public class ReadingServiceImpl implements ReadingService {

    @Autowired
    private ReadingHistoryMapper historyMapper;


    @Override
    public void recordReading(int userId, int novelId) {
        historyMapper.addRecent(userId,novelId);
    }

    @Override
    public List<Novel> getRecentRead(int userId) {
      return   historyMapper.getRecentRead(userId);
    }

    @Override
    public List<Novel> getRecommendations(int userId) {
        List<Novel> recentReads = historyMapper.getRecentRead(userId);

        // 检查是否有阅读记录
        if (recentReads == null || recentReads.isEmpty()) {
            return Collections.emptyList();
        }

        Set<Integer> categoryIds = recentReads.stream()//将recentReads转化为数据流
                .map(Novel::getCategoryId)//提取特征：每本小说的分类ID
                .filter(Objects::nonNull) // 过滤空值
                .collect(Collectors.toSet());//自动去重，结果聚合

        Set<Integer> authorIds = recentReads.stream()
                .map(Novel::getAuthorId)
                .filter(Objects::nonNull) // 过滤空值
                .collect(Collectors.toSet());

        // 检查分类和作者是否有效
        if (categoryIds.isEmpty() && authorIds.isEmpty()) {
            return Collections.emptyList();
        }

        return historyMapper.findRecommendations(categoryIds, authorIds, userId, 4);
    }

}
