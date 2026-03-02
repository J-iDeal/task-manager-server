package com.jili.taskmanager.service;

import com.jili.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class StatisticsService {

    private final TaskRepository taskRepository;

    public StatisticsService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // 任务总数
    public Long getTotalTasks() {
        return taskRepository.countAllTasks();
    }

    // 已完成任务
    public Long getCompletedTasks() {
        return taskRepository.countCompletedTasks();
    }

    // 未完成任务
    public Long getUncompletedTasks() {
        return taskRepository.countUncompletedTasks();
    }

    // 按分类统计
    public List<Map<String, Object>> getTasksByCategory() {
        List<Object[]> result = taskRepository.countTasksByCategory();

        List<Map<String, Object>> list = new ArrayList<>();

        for (Object[] row : result) {
            Map<String, Object> map = new HashMap<>();
            map.put("categoryName", row[0]);
            map.put("count", row[1]);
            list.add(map);
        }

        return list;
    }
}