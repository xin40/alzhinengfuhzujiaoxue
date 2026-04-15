package com.wxh.aiplatformbackend.controller;

import com.wxh.aiplatformbackend.common.Result;
import com.wxh.aiplatformbackend.service.TeacherAnalyticsService;
import com.wxh.aiplatformbackend.vo.ClassStatisticsVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teacher")
public class TeacherAnalyticsController {

    private final TeacherAnalyticsService teacherAnalyticsService;

    public TeacherAnalyticsController(TeacherAnalyticsService teacherAnalyticsService) {
        this.teacherAnalyticsService = teacherAnalyticsService;
    }

    @GetMapping("/class/statistics")
    public Result<ClassStatisticsVO> getClassStatistics() {
        ClassStatisticsVO vo = teacherAnalyticsService.getClassStatistics();
        return Result.success(vo);
    }
}