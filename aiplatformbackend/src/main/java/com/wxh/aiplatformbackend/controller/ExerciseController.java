package com.wxh.aiplatformbackend.controller;

import com.wxh.aiplatformbackend.common.Result;
import com.wxh.aiplatformbackend.entity.Exercise;
import com.wxh.aiplatformbackend.service.ExerciseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/exercise")
public class ExerciseController {

    private final ExerciseService exerciseService;

    public ExerciseController(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    @GetMapping("/list")
    public Result<List<Exercise>> list() {
        return Result.success(exerciseService.listExercises());
    }
}
