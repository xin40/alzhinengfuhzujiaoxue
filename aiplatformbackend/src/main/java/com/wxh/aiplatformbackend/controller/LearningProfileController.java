package com.wxh.aiplatformbackend.controller;

import com.wxh.aiplatformbackend.common.Result;
import com.wxh.aiplatformbackend.entity.LearningProfile;
import com.wxh.aiplatformbackend.service.LearningProfileService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LearningProfileController {

    private final LearningProfileService profileService;

    public LearningProfileController(LearningProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/profile/generate")
    public Result<LearningProfile> generate(@RequestParam Long userId) {
        return Result.success(profileService.generateProfile(userId));
    }


    @GetMapping("/profile/generate1")
    public Result<LearningProfile> generate1(@RequestParam Long userId) {
        return Result.success(profileService.generateProfile1(userId));
    }


    @GetMapping("/profile/ai-frequency")
    public Result<LearningProfileService.AiFrequencyResult> aiFrequency(@RequestParam Long userId) {
        return Result.success(profileService.aiFrequencyInWeek(userId));
    }


    @GetMapping("/profile/exercise-count")
    public Result<LearningProfileService.ExerciseCountResult> exerciseCount(@RequestParam Long userId) {
        return Result.success(profileService.exerciseCount(userId));
    }
}
