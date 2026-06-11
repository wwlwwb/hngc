package com.henan.dms.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.henan.dms.dto.BuildingSearchDto;
import com.henan.dms.entity.Building;
import com.henan.dms.mapper.BuildingMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class BuildingService {

    @Autowired
    private BuildingMapper buildingMapper;

    public Map<String, Object> getAllByCon(BuildingSearchDto dto) {
        Page<Building> page = new Page<>(dto.getPageNo(), dto.getSize());
        QueryWrapper<Building> wrapper = new QueryWrapper<>();
        if (dto.getName() != null && !dto.getName().isEmpty()) {
            wrapper.like("name", dto.getName());
        }
        if (dto.getAdminId() != null) {
            wrapper.eq("admin_id", dto.getAdminId());
        }
        wrapper.orderByDesc("create_time");
        Page<Building> buildingPage = buildingMapper.selectPage(page, wrapper);
        Map<String, Object> result = new HashMap<>();
        result.put("data", buildingPage.getRecords());
        result.put("count", buildingPage.getTotal());
        return result;
    }

    @Transactional
    public void add(Building building) {
        buildingMapper.insert(building);
    }

    @Transactional
    public void update(Building building) {
        buildingMapper.updateById(building);
    }

    @Transactional
    public void delete(Integer id) {
        buildingMapper.deleteById(id);
    }
}
