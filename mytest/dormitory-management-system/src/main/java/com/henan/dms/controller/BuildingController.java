package com.henan.dms.controller;

import com.henan.dms.dto.BuildingSearchDto;
import com.henan.dms.entity.Building;
import com.henan.dms.service.BuildingService;
import com.henan.dms.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/building")
public class BuildingController {

    @Autowired
    private BuildingService buildingService;

    @PostMapping("/getAllByCon")
    public Result getAllByCon(@RequestBody BuildingSearchDto dto) {
        Map<String, Object> result = buildingService.getAllByCon(dto);
        return Result.success(result);
    }

    @PostMapping("/add")
    public Result add(@Valid @RequestBody Building building) {
        try {
            buildingService.add(building);
            return Result.success("添加成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }

    @PostMapping("/update")
    public Result update(@Valid @RequestBody Building building) {
        try {
            buildingService.update(building);
            return Result.success("更新成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }

    @PostMapping("/delById")
    public Result delById(@RequestParam Integer id) {
        try {
            buildingService.delete(id);
            return Result.success("删除成功", null);
        } catch (RuntimeException e) {
            return Result.fail(20001, e.getMessage());
        }
    }
}
