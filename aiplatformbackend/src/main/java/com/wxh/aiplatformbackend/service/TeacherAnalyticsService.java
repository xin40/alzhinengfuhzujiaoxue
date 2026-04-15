package com.wxh.aiplatformbackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wxh.aiplatformbackend.entity.AiRecord;
import com.wxh.aiplatformbackend.entity.Submission;
import com.wxh.aiplatformbackend.entity.User;
import com.wxh.aiplatformbackend.mapper.AiRecordMapper;
import com.wxh.aiplatformbackend.mapper.SubmissionMapper;
import com.wxh.aiplatformbackend.mapper.UserMapper;
import com.wxh.aiplatformbackend.vo.ClassStatisticsVO;
import org.springframework.stereotype.Service;

@Service
public class TeacherAnalyticsService {

    private final UserMapper userMapper;
    private final AiRecordMapper aiRecordMapper;
    private final SubmissionMapper submissionMapper;

    public TeacherAnalyticsService(UserMapper userMapper, AiRecordMapper aiRecordMapper, SubmissionMapper submissionMapper) {
        this.userMapper = userMapper;
        this.aiRecordMapper = aiRecordMapper;
        this.submissionMapper = submissionMapper;
    }

    public ClassStatisticsVO getClassStatistics() {
        ClassStatisticsVO vo = new ClassStatisticsVO();

        QueryWrapper<User> userWrapper = new QueryWrapper<>();
        userWrapper.eq("role", "student");
        Long totalStudentCount = userMapper.selectCount(userWrapper);
        vo.setTotalStudentCount(totalStudentCount.intValue());

        Long totalAiUsageCount = aiRecordMapper.selectCount(null);
        vo.setTotalAiUsageCount(totalAiUsageCount.intValue());

        Long totalSubmissionCount = submissionMapper.selectCount(null);
        vo.setTotalSubmissionCount(totalSubmissionCount.intValue());

        if (totalStudentCount > 0) {
            Double avgAiUsage = (double) totalAiUsageCount / totalStudentCount;
            Integer avgSubmission = (int) Math.round((double) totalSubmissionCount / totalStudentCount);
            vo.setAvgAiUsage(avgAiUsage);
            vo.setAvgSubmission(avgSubmission);
        } else {
            vo.setAvgAiUsage(0.0);
            vo.setAvgSubmission(0);
        }

        return vo;
    }
}