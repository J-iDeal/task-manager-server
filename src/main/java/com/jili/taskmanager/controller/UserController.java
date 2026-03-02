package com.jili.taskmanager.controller;

import com.jili.taskmanager.common.ResponseResult;
import com.jili.taskmanager.entity.User;
import com.jili.taskmanager.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 新增用户
    @PostMapping("/create")
    public ResponseResult<User> createUser(@RequestBody User user) {
        User u = userService.createUser(user);
        return ResponseResult.success(u, "用户创建成功");
    }

    // 查询所有用户
    @GetMapping("/list")
    public ResponseResult<List<User>> getAllUsers() {
        List<User> list = userService.getAllUsers();
        return ResponseResult.success(list);
    }

    // 根据 ID 查询
    @GetMapping("/{id}")
    public ResponseResult<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseResult.fail("用户不存在");
        }
        return ResponseResult.success(user);
    }

    // 删除用户（真实删除）
    // @PostMapping("/delete/{id}")
    // public String deleteUser(@PathVariable Long id) {
    //     userService.deleteUser(id);
    //     return ResponseResult.success(null, "删除成功");
    // }
    // 删除用户（逻辑删除）
    @PostMapping("/delete/{id}")
    public ResponseResult<String> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseResult.success(null, "删除成功");
    }

    // 修改用户
    @PostMapping("/update")
    public ResponseResult<User> updateUser(@RequestBody User user) {
        User u = userService.updateUser(user);
        return ResponseResult.success(u, "修改成功");
    }

    // 分页查询
    @GetMapping("/page")
    public ResponseResult<Page<User>> getUsersByPage(
            @RequestParam int page,
            @RequestParam int size) {

        Page<User> result = userService.getUsersByPage(page, size);
        return ResponseResult.success(result);
    }

    // 条件搜索用户 + 分页
    @GetMapping("/search")
    public ResponseResult<Page<User>> searchUsers(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) Integer minAge,
            @RequestParam(required = false) Integer maxAge,
            @RequestParam int page,
            @RequestParam int size) {
        Page<User> result = userService.searchUsers(username, minAge, maxAge, page, size);
        return ResponseResult.success(result);
    }
}