package com.wxh.aiplatformbackend.controller;

import com.wxh.aiplatformbackend.common.Result;
import com.wxh.aiplatformbackend.entity.User;
import com.wxh.aiplatformbackend.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/user/add")
    public Result<String> addUser() {
        User user = new User();
        user.setUsername("student1");
        user.setPassword("123456");
        user.setRole("student");
        userService.save(user);
        return Result.success("用户添加成功", null);
    }

    @GetMapping("/user/delete")
   public Result<String> delete(@RequestParam long id) {
        userService.removeById(id);
        return Result.success("用户删除成功", null);
    }

    @GetMapping("/user/update")
    public Result<String> update(@RequestBody User user) {
        userService.updateById(user);
        return Result.success("用户更新成功", null);
    }

    @GetMapping("/user/getById")
    public Result<User> getById(@RequestParam long id) {
        User user = userService.getById(id);
        return Result.success("查询成功", user);
    }

    @GetMapping("/user/list")
    public Result<List<User>> list() {
        List<User> userList = userService.list();
        return Result.success("查询成功", userList);
    }
}
