package com.nwu.service.impl;

import com.nwu.mapper.EmpMapper;
import com.nwu.pojo.Emp;
import com.nwu.pojo.PageBean;
import com.nwu.service.DeptService;
import com.nwu.service.EmpService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;

    //查询全部员工数据,分页查询
    @Override
    public PageBean list(Integer page, Integer pageSize, String name, Short gender, LocalDate begin, LocalDate end){
        //获取总记录数量
        Long count = empMapper.count(name,gender,begin,end);

        //获取查询页面的记录列表
        Integer start=(page-1)*pageSize;
        List<Emp> empList= empMapper.list(start,pageSize,name,gender,begin,end);

        PageBean pagebean=new PageBean();
        pagebean.setTotal(count);
        pagebean.setRows(empList);

        return pagebean;
    }

    //批量输出员工信息
    @Override
    public void delete(Integer[] ids) {
        empMapper.delete(ids);
    }

    //添加员工信息
    @Override
    public void add(Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.add(emp);
    }

    @Override
    public Emp getById(Integer id) {
        return empMapper.getById(id);
    }

    @Override
    public void update(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
    }

    @Override
    public Emp login(Emp emp) {
        return empMapper.login(emp);
    }
}
