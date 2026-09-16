package com.henan.dms.controller;

import com.henan.dms.dto.UserSearchDto;
import com.henan.dms.entity.User;
import com.henan.dms.service.UserService;
import com.henan.dms.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户登录（无需token）
     */
    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        try {
            Map<String, Object> result = userService.login(user.getUsername(), user.getPassword());
            return Result.success("登录成功", result);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }

    /**
     * 退出登录
     */
    @PostMapping("/loginOut")
    public Result logout() {
        return Result.success("退出成功！", null);
    }

    /**
     * 获取当前用户信息
     */
    @GetMapping("/getInfo")
    public Result getUserInfo(String token) {
        if (token == null || token.trim().isEmpty()) {
            return Result.fail(20001, "请携带token！");
        }
        try {
            Map<String, Object> info = userService.getUserInfo(token);
            return Result.success(info);
        } catch (Exception e) {
            return Result.fail(20001, "token无效或已过期");
        }
    }

    /**
     * 分页条件查询用户
     */
    @PostMapping("/getAllByCon")
    public Result getAllByCon(@RequestBody UserSearchDto dto) {
        Map<String, Object> result = userService.getAllUsersByCon(dto);
        return Result.success(result);
    }

    /**
     * 新增用户
     */
    @PostMapping("/add")
    public Result add(@Valid @RequestBody User user) {
        try {
            userService.addUser(user);
            return Result.success("添加成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }

    /**
     * 更新用户
     */
    @PostMapping("/update")
    public Result update(@Valid @RequestBody User user) {
        try {
            userService.updateUser(user);
            return Result.success("更新成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }

    /**
     * 删除用户
     */
    @PostMapping("/delById")
    public Result delById(@RequestParam Integer id) {
        try {
            userService.deleteUser(id);
            return Result.success("删除成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }
}
