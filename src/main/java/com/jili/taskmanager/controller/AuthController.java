package com.jili.taskmanager.controller;

import com.jili.taskmanager.common.ResponseResult;
import com.jili.taskmanager.entity.User;
import com.jili.taskmanager.repository.UserRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseResult<String> login(@RequestBody LoginForm form) {

        if (form.getUsername() == null || form.getUsername().isEmpty()
                || form.getPassword() == null || form.getPassword().isEmpty()) {
            return ResponseResult.fail("用户名或密码不能为空");
        }

        // 查询数据库用户
        Optional<User> optionalUser =
                userRepository.findByUsernameAndDeletedFalse(form.getUsername());

        if (optionalUser.isEmpty()) {
            return ResponseResult.fail("用户不存在");
        }

        User user = optionalUser.get();

        // 校验密码
        if (!user.getPassword().equals(form.getPassword())) {
            return ResponseResult.fail("密码错误");
        }

        // 生成 token
        String token = UUID.randomUUID().toString();

        return ResponseResult.success(token, "登录成功");
    }

    // 保留你原来的内部类
    public static class LoginForm {
        private String username;
        private String password;

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
}