package com.jili.taskmanager.service;

import com.jili.taskmanager.common.TaskStatus;
import com.jili.taskmanager.entity.Category;
import com.jili.taskmanager.entity.Task;
import com.jili.taskmanager.entity.User;
import com.jili.taskmanager.repository.CategoryRepository;
import com.jili.taskmanager.repository.TaskRepository;
import com.jili.taskmanager.repository.UserRepository;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public TaskService(TaskRepository taskRepository,
                       UserRepository userRepository,
                       CategoryRepository categoryRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    // 创建任务
    public Task createTask(String title, String description, Long userId, Long categoryId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("分类不存在"));

        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setUser(user);
        task.setCategory(category);
        task.setStatus(TaskStatus.TODO);
        task.setCreateTime(LocalDateTime.now());
        task.setUpdateTime(LocalDateTime.now());

        return taskRepository.save(task);
    }

    // 任务详情
    public Task getTaskById(Long id) {
        Task task = taskRepository.findById(id).orElse(null);
        if (task == null || task.getDeleted()) {
            return null;
        }
        return task;
    }

    // 删除任务（逻辑删除）
    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("任务不存在"));
        task.setDeleted(true);
        taskRepository.save(task);
    }

    // 修改任务
    public Task updateTask(Long id, String title, String description, Long categoryId) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("任务不存在"));

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("分类不存在"));

        task.setTitle(title);
        task.setDescription(description);
        task.setCategory(category);
        task.setUpdateTime(LocalDateTime.now());

        return taskRepository.save(task);
    }

    // 修改任务状态
    public Task updateStatus(Long id, Integer status) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("任务不存在"));

        task.setStatus(status);
        task.setUpdateTime(LocalDateTime.now());

        return taskRepository.save(task);
    }

    // 任务列表（分页 + 条件查询）
    public Page<Task> searchTasks(
            String keyword,
            Integer status,
            Long categoryId,
            Long userId,
            int page,
            int size) {

        Pageable pageable = PageRequest.of(page - 1, size);

        Specification<Task> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // 逻辑删除过滤
            predicates.add(cb.isFalse(root.get("deleted")));

            if (keyword != null && !keyword.isEmpty()) {
                predicates.add(cb.like(root.get("title"), "%" + keyword + "%"));
            }

            if (status != null) {
                predicates.add(cb.equal(root.get("status"), status));
            }

            if (categoryId != null) {
                predicates.add(cb.equal(root.get("category").get("id"), categoryId));
            }

            if (userId != null) {
                predicates.add(cb.equal(root.get("user").get("id"), userId));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return taskRepository.findAll(spec, pageable);
    }
}