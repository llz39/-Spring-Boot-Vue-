package com.novel.controller;


import com.novel.pojo.Result;
import com.novel.service.ReadingService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/reading")
@RequiredArgsConstructor
public class ReadingController {

    @Autowired
    private ReadingService readingService;


    @PostMapping("/record/{userId}/{novelId}")
    public Result recordReading(@PathVariable int userId, @PathVariable int novelId) {
        readingService.recordReading(userId,novelId);
        return Result.success("success");
    }

    @GetMapping("/getRecent/{userId}")
    public Result getRecent(@PathVariable int userId){
     return Result.success(readingService.getRecentRead(userId));
    }

    @GetMapping("/recommend/{userId}")
    public Result getRecommendations(@PathVariable int userId) {
        return Result.success(readingService.getRecommendations(userId));
    }

}
