package com.henan.dms.controller;

import com.henan.dms.dto.DormitorySearchDto;
import com.henan.dms.entity.Dormitory;
import com.henan.dms.service.DormitoryService;
import com.henan.dms.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/dormitory")
public class DormitoryController {

    @Autowired
    private DormitoryService dormitoryService;

    @PostMapping("/getAllByCon")
    public Result getAllByCon(@RequestBody DormitorySearchDto dto) {
        Map<String, Object> result = dormitoryService.getAllByCon(dto);
        return Result.success(result);
    }

    @PostMapping("/add")
    public Result add(@Valid @RequestBody Dormitory dormitory) {
        try {
            dormitoryService.add(dormitory);
            return Result.success("添加成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }

    @PostMapping("/update")
    public Result update(@Valid @RequestBody Dormitory dormitory) {
        try {
            dormitoryService.update(dormitory);
            return Result.success("更新成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }

    @PostMapping("/delById")
    public Result delById(@RequestParam Integer id) {
        try {
            dormitoryService.delete(id);
            return Result.success("删除成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }
}
