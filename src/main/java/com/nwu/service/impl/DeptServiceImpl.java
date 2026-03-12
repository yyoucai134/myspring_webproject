package com.nwu.service.impl;

import com.nwu.mapper.DeptMapper;
import com.nwu.pojo.Dept;
import com.nwu.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static java.time.LocalDateTime.now;

@Service
public class DeptServiceImpl implements DeptService {

    @Autowired
    private DeptMapper deptMapper;

    @Override
    public List<Dept> list()
    {
        List<Dept> deptList=deptMapper.list();
        return deptList;
    }

    @Override
    public void delete(Integer id){
        deptMapper.delete(id);
    }

    @Override
    public void add(Dept dept){
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.add(dept);
    }

    @Override
    public Dept getById(Integer id)
    {
       Dept deptById= deptMapper.getById(id);
       return deptById;
    }

    @Override
    public void update(Dept dept){
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);
    }
}
