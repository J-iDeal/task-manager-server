package com.jili.taskmanager.repository;

import com.jili.taskmanager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long>, JpaSpecificationExecutor<Task> {
    // 任务总数
    @Query("SELECT COUNT(t) FROM Task t WHERE t.deleted = false")
    Long countAllTasks();

    // 已完成任务数量
    @Query("SELECT COUNT(t) FROM Task t WHERE t.status = 3 AND t.deleted = false")
    Long countCompletedTasks();

    // 未完成任务数量
    @Query("SELECT COUNT(t) FROM Task t WHERE t.status != 3 AND t.deleted = false")
    Long countUncompletedTasks();

    // 按分类统计
    @Query("""
            SELECT t.category.name, COUNT(t)
            FROM Task t
            WHERE t.deleted = false
            GROUP BY t.category.name
            """)
    List<Object[]> countTasksByCategory();
}