package com.jili.taskmanager.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonFormat;

@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 用户名
    @Column(nullable = false, unique = true)
    private String username;

    // 密码
    @Column(nullable = false)
    private String password;

    // 年龄
    private Integer age;

    // 创建时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    // 逻辑删除字段，默认未删除
    @Column(nullable = false)
    private Boolean deleted = false; // false 表示未删除，true 表示已删除
}