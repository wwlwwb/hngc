package com.henan.dms.controller;

import com.henan.dms.dto.StudentSearchDto;
import com.henan.dms.entity.Student;
import com.henan.dms.service.StudentService;
import com.henan.dms.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/getAllByCon")
    public Result getAllByCon(@RequestBody StudentSearchDto dto) {
        Map<String, Object> result = studentService.getAllByCon(dto);
        return Result.success(result);
    }

    @PostMapping("/add")
    public Result add(@Valid @RequestBody Student student) {
        try {
            studentService.add(student);
            return Result.success("添加成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }

    @PostMapping("/update")
    public Result update(@Valid @RequestBody Student student) {
        try {
            studentService.update(student);
            return Result.success("更新成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }

    @PostMapping("/delById")
    public Result delById(@RequestParam Integer id) {
        try {
            studentService.delete(id);
            return Result.success("删除成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }
}
