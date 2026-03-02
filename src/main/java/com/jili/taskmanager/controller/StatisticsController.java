package com.jili.taskmanager.controller;

import com.jili.taskmanager.common.ResponseResult;
import com.jili.taskmanager.service.StatisticsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/statistics")
public class StatisticsController {

    private final StatisticsService statisticsService;

    public StatisticsController(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    // 任务总数
    @GetMapping("/tasks/total")
    public ResponseResult<Long> totalTasks() {
        return ResponseResult.success(statisticsService.getTotalTasks());
    }

    // 已完成任务
    @GetMapping("/tasks/completed")
    public ResponseResult<Long> completedTasks() {
        return ResponseResult.success(statisticsService.getCompletedTasks());
    }

    // 未完成任务
    @GetMapping("/tasks/uncompleted")
    public ResponseResult<Long> uncompletedTasks() {
        return ResponseResult.success(statisticsService.getUncompletedTasks());
    }

    // 按分类统计
    @GetMapping("/tasks/category")
    public ResponseResult<List<Map<String, Object>>> tasksByCategory() {
        return ResponseResult.success(statisticsService.getTasksByCategory());
    }
}