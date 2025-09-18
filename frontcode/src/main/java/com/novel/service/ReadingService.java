package com.novel.service;

import com.novel.pojo.Novel;
import com.novel.pojo.ReadingHistory;

import java.util.List;

public interface ReadingService {
    
    void recordReading(int userId, int novelId);

    List<Novel> getRecentRead(int userId);

    List<Novel> getRecommendations(int userId);
}
