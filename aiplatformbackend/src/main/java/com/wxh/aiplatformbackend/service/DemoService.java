package com.wxh.aiplatformbackend.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wxh.aiplatformbackend.entity.User;
import com.wxh.aiplatformbackend.mapper.UserMapper;
import org.springframework.stereotype.Service;
@Service
public class DemoService extends ServiceImpl<UserMapper, User> {

    public String getWelcomeMessage() {
        return "AI Programming Teaching Platform Backend";
    }
}
