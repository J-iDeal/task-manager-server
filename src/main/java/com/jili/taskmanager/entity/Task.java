package com.jili.taskmanager.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import com.jili.taskmanager.common.TaskStatus;

@Data
@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 任务标题
    @Column(nullable = false)
    private String title;

    // 任务描述
    private String description;

    // 任务状态 1 待处理 2 进行中 3 已完成 4 已取消
    @Column(nullable = false)
    private Integer status = TaskStatus.TODO;

    // 所属用户
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // 分类
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    // 创建时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    // 更新时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    // 逻辑删除
    @Column(nullable = false)
    private Boolean deleted = false;
}