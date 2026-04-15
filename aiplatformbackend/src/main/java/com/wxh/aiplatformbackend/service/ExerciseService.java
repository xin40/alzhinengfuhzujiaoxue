package com.wxh.aiplatformbackend.service;

import com.wxh.aiplatformbackend.entity.Exercise;
import com.wxh.aiplatformbackend.mapper.ExerciseMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExerciseService {

    private final ExerciseMapper exerciseMapper;

    public ExerciseService(ExerciseMapper exerciseMapper) {
        this.exerciseMapper = exerciseMapper;
    }

    public List<Exercise> listExercises() {
        return exerciseMapper.selectList(null);
    }
}
