package com.jili.taskmanager.repository;

import com.jili.taskmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {
    // 根据用户名查询用户（登录用）（未被逻辑删除）
    Optional<User> findByUsernameAndDeletedFalse(String username);
}

