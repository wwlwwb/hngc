package com.henan.dms.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.henan.dms.dto.AbsentSearchDto;
import com.henan.dms.entity.Absent;
import com.henan.dms.mapper.AbsentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class AbsentService {

    @Autowired
    private AbsentMapper absentMapper;

    public Map<String, Object> getAllByCon(AbsentSearchDto dto) {
        Page<Absent> page = new Page<>(dto.getPageNo(), dto.getSize());
        QueryWrapper<Absent> wrapper = new QueryWrapper<>();
        if (dto.getStudentId() != null) {
            wrapper.eq("student_id", dto.getStudentId());
        }
        if (dto.getReason() != null && !dto.getReason().isEmpty()) {
            wrapper.like("reason", dto.getReason());
        }
        wrapper.orderByDesc("create_date");
        Page<Absent> absentPage = absentMapper.selectPage(page, wrapper);
        Map<String, Object> result = new HashMap<>();
        result.put("data", absentPage.getRecords());
        result.put("count", absentPage.getTotal());
        return result;
    }

    @Transactional
    public void add(Absent absent) {
        absentMapper.insert(absent);
    }

    @Transactional
    public void update(Absent absent) {
        absentMapper.updateById(absent);
    }

    @Transactional
    public void delete(Integer id) {
        absentMapper.deleteById(id);
    }
}
