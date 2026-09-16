package com.henan.dms.controller;

import com.henan.dms.dto.AbsentSearchDto;
import com.henan.dms.entity.Absent;
import com.henan.dms.service.AbsentService;
import com.henan.dms.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/absent")
public class AbsentController {

    @Autowired
    private AbsentService absentService;

    @PostMapping("/getAllByCon")
    public Result getAllByCon(@RequestBody AbsentSearchDto dto) {
        Map<String, Object> result = absentService.getAllByCon(dto);
        return Result.success(result);
    }

    @PostMapping("/add")
    public Result add(@Valid @RequestBody Absent absent) {
        try {
            absentService.add(absent);
            return Result.success("添加成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }

    @PostMapping("/update")
    public Result update(@Valid @RequestBody Absent absent) {
        try {
            absentService.update(absent);
            return Result.success("更新成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }

    @PostMapping("/delById")
    public Result delById(@RequestParam Integer id) {
        try {
            absentService.delete(id);
            return Result.success("删除成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }
}
