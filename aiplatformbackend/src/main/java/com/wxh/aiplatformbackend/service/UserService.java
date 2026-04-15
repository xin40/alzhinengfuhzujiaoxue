package com.wxh.aiplatformbackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wxh.aiplatformbackend.entity.User;
import com.wxh.aiplatformbackend.mapper.UserMapper;
import org.springframework.stereotype.Service;

@Service
public class UserService  extends ServiceImpl<UserMapper,User>{

    public User login(String username, String password) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username);
        wrapper.last("LIMIT 1");
        User user = this.getOne(wrapper);

        if (user == null) {
            return null;
        }

        if (!user.getPassword().equals(password)) {
            return null;
        }

        return user;
    }
}
