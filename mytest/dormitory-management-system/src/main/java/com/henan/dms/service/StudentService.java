package com.henan.dms.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.henan.dms.dto.StudentSearchDto;
import com.henan.dms.entity.Student;
import com.henan.dms.mapper.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class StudentService {

    @Autowired
    private StudentMapper studentMapper;

    public Map<String, Object> getAllByCon(StudentSearchDto dto) {
        Page<Student> page = new Page<>(dto.getPageNo(), dto.getSize());
        QueryWrapper<Student> wrapper = new QueryWrapper<>();
        if (dto.getName() != null && !dto.getName().isEmpty()) {
            wrapper.like("name", dto.getName());
        }
        if (dto.getGender() != null && !dto.getGender().isEmpty()) {
            wrapper.eq("gender", dto.getGender());
        }
        if (dto.getState() != null && !dto.getState().isEmpty()) {
            wrapper.eq("state", dto.getState());
        }
        wrapper.orderByDesc("create_date");
        Page<Student> studentPage = studentMapper.selectPage(page, wrapper);
        Map<String, Object> result = new HashMap<>();
        result.put("data", studentPage.getRecords());
        result.put("count", studentPage.getTotal());
        return result;
    }

    @Transactional
    public void add(Student student) {
        // 检查学号唯一性
        QueryWrapper<Student> wrapper = new QueryWrapper<>();
        wrapper.eq("number", student.getNumber());
        if (studentMapper.selectOne(wrapper) != null) {
            throw new RuntimeException("学号已存在");
        }
        studentMapper.insert(student);
    }

    @Transactional
    public void update(Student student) {
        studentMapper.updateById(student);
    }

    @Transactional
    public void delete(Integer id) {
        studentMapper.deleteById(id);
    }
}
