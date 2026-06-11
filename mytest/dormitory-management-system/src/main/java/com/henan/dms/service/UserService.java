package com.henan.dms.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.henan.dms.dto.UserSearchDto;
import com.henan.dms.entity.User;
import com.henan.dms.mapper.UserMapper;
import com.henan.dms.utils.JWTUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    /**
     * 用户登录
     */
    public Map<String, Object> login(String username, String password) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username);
        User user = userMapper.selectOne(wrapper);

        if (user == null) {
            throw new RuntimeException("用户名或密码错误");
        }

        // BCrypt密码验证（兼容旧数据中可能存在的明文密码）
        if (!passwordEncoder.matches(password, user.getPassword())) {
            // 兼容明文密码（仅用于过渡期）
            if (!password.equals(user.getPassword())) {
                throw new RuntimeException("用户名或密码错误");
            }
        }

        String token = JWTUtils.getToken(user.getId(), user.getUsername());
        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("user", user);
        return result;
    }

    /**
     * 获取用户信息
     */
    public Map<String, Object> getUserInfo(String token) {
        io.jsonwebtoken.Claims claims = JWTUtils.parseToken(token);
        Object username = claims.get("username");
        Map<String, Object> map = new HashMap<>();
        map.put("name", username);
        map.put("avatar", "http://localhost:8081/dms/images/avatar.png");
        return map;
    }

    /**
     * 分页查询用户
     */
    public Map<String, Object> getAllUsersByCon(UserSearchDto dto) {
        Page<User> page = new Page<>(dto.getPageNo(), dto.getSize());
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        if (dto.getUsername() != null && !dto.getUsername().isEmpty()) {
            wrapper.like("username", dto.getUsername());
        }
        if (dto.getFlag() != null) {
            wrapper.eq("flag", dto.getFlag());
        }
        wrapper.orderByDesc("create_time");
        Page<User> userPage = userMapper.selectPage(page, wrapper);
        Map<String, Object> result = new HashMap<>();
        result.put("data", userPage.getRecords());
        result.put("count", userPage.getTotal());
        return result;
    }

    /**
     * 添加用户
     */
    @Transactional
    public void addUser(User user) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", user.getUsername());
        if (userMapper.selectOne(wrapper) != null) {
            throw new RuntimeException("用户名已存在");
        }
        // 密码加密
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userMapper.insert(user);
    }

    /**
     * 更新用户
     */
    @Transactional
    public void updateUser(User user) {
        String oldUserName = user.getOldUserName();
        String newUserName = user.getUsername();
        if (oldUserName != null && !oldUserName.equals(newUserName)) {
            QueryWrapper<User> wrapper = new QueryWrapper<>();
            wrapper.eq("username", newUserName);
            if (userMapper.selectOne(wrapper) != null) {
                throw new RuntimeException("用户名已存在，请重新填写");
            }
        }
        // 如果密码不为空，则加密更新
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        userMapper.updateById(user);
    }

    /**
     * 删除用户
     */
    @Transactional
    public void deleteUser(Integer userId) {
        if (userId == 1) {
            throw new RuntimeException("不能删除超级管理员");
        }
        userMapper.deleteById(userId);
    }
}
