package com.wxh.aiplatformbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wxh.aiplatformbackend.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
