package com.wxh.aiplatformbackend.service;

import com.wxh.aiplatformbackend.entity.AiRecord;
import com.wxh.aiplatformbackend.mapper.AiRecordMapper;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    private final AiRecordMapper aiRecordMapper;

    public AiService(AiRecordMapper aiRecordMapper) {
        this.aiRecordMapper = aiRecordMapper;
    }

    public String askAi(Long userId, String question) {
        String aiAnswer = "【AI建议】请检查循环条件与变量初始化是否正确。";

        AiRecord record = new AiRecord();
        record.setUserId(userId);
        record.setQuestion(question);
        record.setAiAnswer(aiAnswer);
        aiRecordMapper.insert(record);

        return aiAnswer;
    }
}
