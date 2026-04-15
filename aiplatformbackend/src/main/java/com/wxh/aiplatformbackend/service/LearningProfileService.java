package com.wxh.aiplatformbackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wxh.aiplatformbackend.entity.AiRecord;
import com.wxh.aiplatformbackend.entity.LearningProfile;
import com.wxh.aiplatformbackend.entity.Submission;
import com.wxh.aiplatformbackend.mapper.AiRecordMapper;
import com.wxh.aiplatformbackend.mapper.LearningProfileMapper;
import com.wxh.aiplatformbackend.mapper.SubmissionMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class LearningProfileService {

    private final LearningProfileMapper profileMapper;
    private final AiRecordMapper aiRecordMapper;
    private final SubmissionMapper submissionMapper;

    public LearningProfileService(LearningProfileMapper profileMapper,
                                  AiRecordMapper aiRecordMapper,
                                  SubmissionMapper submissionMapper) {
        this.profileMapper = profileMapper;
        this.aiRecordMapper = aiRecordMapper;
        this.submissionMapper = submissionMapper;
    }

    public LearningProfile generateProfile(Long userId) {
        Long aiCountLong = aiRecordMapper.selectCount(new QueryWrapper<AiRecord>().eq("user_id", userId));
        int aiCount = Math.toIntExact(aiCountLong);

        Long submitCountLong = submissionMapper.selectCount(new QueryWrapper<Submission>().eq("user_id", userId));
        int submitCount = Math.toIntExact(submitCountLong);

        String level;
        if (aiCount + submitCount >= 10) {
            level = "高活跃";
        } else if (aiCount + submitCount >= 5) {
            level = "中活跃";
        } else {
            level = "低活跃";
        }

        LearningProfile profile = new LearningProfile();
        profile.setUserId(userId);
        profile.setAiUsageCount(aiCount);
        profile.setSubmissionCount(submitCount);
        profile.setActivityLevel(level);

        profileMapper.insert(profile);
        return profile;
    }

    /**
     * 功能1：学习画像智能插入/更新
     * 先统计最新数据，查询是否已有该用户的学习画像
     * - 如果不存在 → 插入新数据
     * - 如果存在且数据有变化 → 执行更新
     * - 如果存在但数据无变化 → 不操作，直接返回
     */
    public LearningProfile generateProfile1(Long userId) {
        // 统计最新数据
        Long aiCountLong = aiRecordMapper.selectCount(new QueryWrapper<AiRecord>().eq("user_id", userId));
        int aiCount = Math.toIntExact(aiCountLong);

        Long submitCountLong = submissionMapper.selectCount(new QueryWrapper<Submission>().eq("user_id", userId));
        int submitCount = Math.toIntExact(submitCountLong);

        String level;
        if (aiCount + submitCount >= 10) {
            level = "高活跃";
        } else if (aiCount + submitCount >= 5) {
            level = "中活跃";
        } else {
            level = "低活跃";
        }

        // 查询数据库中是否已有该用户的学习画像（使用selectList避免TooManyResultsException）
        var profileList = profileMapper.selectList(
            new QueryWrapper<LearningProfile>().eq("user_id", userId)
        );

        if (profileList == null || profileList.isEmpty()) {
            // 不存在 → 插入新数据
            LearningProfile profile = new LearningProfile();
            profile.setUserId(userId);
            profile.setAiUsageCount(aiCount);
            profile.setSubmissionCount(submitCount);
            profile.setActivityLevel(level);
            profile.setUpdateTime(LocalDateTime.now());
            profileMapper.insert(profile);
            return profile;
        } else {
            // 存在（取第一条，避免多记录问题）
            LearningProfile existingProfile = profileList.get(0);

            // 检查数据是否有变化（注意处理null的情况）
            Integer existingAiCount = existingProfile.getAiUsageCount();
            Integer existingSubmitCount = existingProfile.getSubmissionCount();
            String existingLevel = existingProfile.getActivityLevel();

            boolean dataChanged = aiCount != existingAiCount
                || submitCount != existingSubmitCount
                || !level.equals(existingLevel);

            if (!dataChanged) {
                // 数据无变化 → 不操作，直接返回
                return existingProfile;
            } else {
                // 数据有变化 → 执行更新
                existingProfile.setAiUsageCount(aiCount);
                existingProfile.setSubmissionCount(submitCount);
                existingProfile.setActivityLevel(level);
                existingProfile.setUpdateTime(LocalDateTime.now());
                profileMapper.updateById(existingProfile);
                return existingProfile;
            }
        }
    }


    public AiFrequencyResult aiFrequencyInWeek(Long userId) {
        LocalDate today = LocalDate.now();
        LocalDate weekAgo = today.minusDays(6);
        LocalDateTime startDateTime = LocalDateTime.of(weekAgo, LocalTime.MIN);
        LocalDateTime endDateTime = LocalDateTime.of(today, LocalTime.MAX);

        Long countLong = aiRecordMapper.selectCount(
            new QueryWrapper<AiRecord>()
                .eq("user_id", userId)
                .between("create_time", startDateTime, endDateTime)
        );
        int aiUsageCountInWeek = Math.toIntExact(countLong);

        AiFrequencyResult result = new AiFrequencyResult();
        result.setUserId(userId);
        result.setAiUsageCountInWeek(aiUsageCountInWeek);
        result.setStartDate(weekAgo);
        result.setEndDate(today);
        return result;
    }


    public ExerciseCountResult exerciseCount(Long userId) {
        Long countLong = submissionMapper.selectCount(
            new QueryWrapper<Submission>().eq("user_id", userId)
        );
        int exerciseCount = Math.toIntExact(countLong);

        ExerciseCountResult result = new ExerciseCountResult();
        result.setUserId(userId);
        result.setExerciseCount(exerciseCount);
        return result;
    }

    // 功能2返回结果类
    public static class AiFrequencyResult {
        private Long userId;
        private Integer aiUsageCountInWeek;
        private LocalDate startDate;
        private LocalDate endDate;

        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public Integer getAiUsageCountInWeek() { return aiUsageCountInWeek; }
        public void setAiUsageCountInWeek(Integer aiUsageCountInWeek) { this.aiUsageCountInWeek = aiUsageCountInWeek; }
        public LocalDate getStartDate() { return startDate; }
        public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
        public LocalDate getEndDate() { return endDate; }
        public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    }

    // 功能3返回结果类
    public static class ExerciseCountResult {
        private Long userId;
        private Integer exerciseCount;

        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public Integer getExerciseCount() { return exerciseCount; }
        public void setExerciseCount(Integer exerciseCount) { this.exerciseCount = exerciseCount; }
    }
}
