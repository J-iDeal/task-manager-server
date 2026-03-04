package com.jili.taskmanager.service;

import com.jili.taskmanager.entity.User;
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
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 新增用户
    public User createUser(User user) {
        // 校验用户名是否已经存在
        userRepository.findByUsernameAndDeletedFalse(user.getUsername())
                .ifPresent(u -> {
                    throw new RuntimeException("用户名已存在");
                });
        // 设置创建时间
        user.setCreateTime(LocalDateTime.now());
        return userRepository.save(user);
    }

    // 查询所有用户
    public List<User> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .filter(u -> !u.getDeleted())
                .toList();
    }

    // 根据 ID 查询用户
    public User getUserById(Long id) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null || user.getDeleted()) {
            return null;
        }
        return user;
    }

    // 删除用户
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        user.setDeleted(true);
        userRepository.save(user);
    }

    // 修改用户（安全更新版本）
    public User updateUser(User user) {
        // 1. 先查数据库
        User dbUser = userRepository.findById(user.getId())
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        // 2. 校验用户名是否重复（排除当前用户自己）
        userRepository.findByUsernameAndDeletedFalse(user.getUsername())
                .filter(u -> !u.getId().equals(user.getId()))
                .ifPresent(u -> {
                    throw new RuntimeException("用户名已存在");
                });
        // 3. 更新需要修改的字段
        dbUser.setUsername(user.getUsername());
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            dbUser.setPassword(user.getPassword());
        }
        dbUser.setAge(user.getAge());
        // 4. 保存
        return userRepository.save(dbUser);
    }

    // 分页查询
    public Page<User> getUsersByPage(int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size); // 前端1开始
        return userRepository.findAll((root, query, cb) -> cb.isFalse(root.get("deleted")), pageable);
    }

    // 条件搜索用户 + 分页
    public Page<User> searchUsers(String username, Integer minAge, Integer maxAge, int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Specification<User> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            // 逻辑删除条件
            predicates.add(cb.isFalse(root.get("deleted")));
            if (username != null && !username.isEmpty()) {
                predicates.add(cb.like(root.get("username"), "%" + username + "%"));
            }
            if (minAge != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("age"), minAge));
            }
            if (maxAge != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("age"), maxAge));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
        return userRepository.findAll(spec, pageable);
    }
}