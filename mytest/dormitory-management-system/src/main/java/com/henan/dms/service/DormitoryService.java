package com.henan.dms.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.henan.dms.dto.DormitorySearchDto;
import com.henan.dms.entity.Dormitory;
import com.henan.dms.mapper.DormitoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class DormitoryService {

    @Autowired
    private DormitoryMapper dormitoryMapper;

    public Map<String, Object> getAllByCon(DormitorySearchDto dto) {
        Page<Dormitory> page = new Page<>(dto.getPageNo(), dto.getSize());
        QueryWrapper<Dormitory> wrapper = new QueryWrapper<>();
        if (dto.getBuildingId() != null) {
            wrapper.eq("building_id", dto.getBuildingId());
        }
        if (dto.getName() != null && !dto.getName().isEmpty()) {
            wrapper.like("name", dto.getName());
        }
        wrapper.orderByDesc("create_time");
        Page<Dormitory> dormitoryPage = dormitoryMapper.selectPage(page, wrapper);
        Map<String, Object> result = new HashMap<>();
        result.put("data", dormitoryPage.getRecords());
        result.put("count", dormitoryPage.getTotal());
        return result;
    }

    @Transactional
    public void add(Dormitory dormitory) {
        dormitoryMapper.insert(dormitory);
    }

    @Transactional
    public void update(Dormitory dormitory) {
        dormitoryMapper.updateById(dormitory);
    }

    @Transactional
    public void delete(Integer id) {
        dormitoryMapper.deleteById(id);
    }
}
