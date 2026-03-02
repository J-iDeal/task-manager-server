package com.jili.taskmanager.controller;

import com.jili.taskmanager.common.ResponseResult;
import com.jili.taskmanager.entity.Task;
import com.jili.taskmanager.service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // 创建任务
    @PostMapping("/create")
    public ResponseResult<Task> createTask(
            @RequestParam String title,
            @RequestParam(required = false) String description,
            @RequestParam Long userId,
            @RequestParam Long categoryId) {

        Task task = taskService.createTask(title, description, userId, categoryId);
        return ResponseResult.success(task, "任务创建成功");
    }

    // 任务详情
    @GetMapping("/{id}")
    public ResponseResult<Task> getTaskById(@PathVariable Long id) {
        Task task = taskService.getTaskById(id);
        if (task == null) {
            return ResponseResult.fail("任务不存在");
        }
        return ResponseResult.success(task);
    }

    // 删除任务（逻辑删除）
    @PostMapping("/delete/{id}")
    public ResponseResult<String> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseResult.success(null, "删除成功");
    }

    // 修改任务
    @PostMapping("/update")
    public ResponseResult<Task> updateTask(
            @RequestParam Long id,
            @RequestParam String title,
            @RequestParam(required = false) String description,
            @RequestParam Long categoryId) {

        Task task = taskService.updateTask(id, title, description, categoryId);
        return ResponseResult.success(task, "修改成功");
    }

    // 修改任务状态
    @PostMapping("/updateStatus")
    public ResponseResult<Task> updateStatus(
            @RequestParam Long id,
            @RequestParam Integer status) {

        Task task = taskService.updateStatus(id, status);
        return ResponseResult.success(task, "状态更新成功");
    }

    // 任务列表（分页 + 条件查询）
    @GetMapping("/search")
    public ResponseResult<Page<Task>> searchTasks(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long userId,
            @RequestParam int page,
            @RequestParam int size) {

        Page<Task> result = taskService.searchTasks(
                keyword, status, categoryId, userId, page, size);

        return ResponseResult.success(result);
    }
}