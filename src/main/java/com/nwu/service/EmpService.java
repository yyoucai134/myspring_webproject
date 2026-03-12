package com.nwu.service;


import com.nwu.pojo.Emp;
import com.nwu.pojo.PageBean;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {
    //查询全部员工数据
    public PageBean list(Integer page, Integer pageSize,String name, Short gender,LocalDate begin,LocalDate end);

    //批量删除员工信息
    public void delete(Integer[] ids);

    //添加员工信息
    public void add(Emp emp);

    //根据id查询员工数据信息
    public Emp getById(Integer id);

    //修改员工数据
    public void update(Emp emp);

    //用户登录功能
    public Emp login(Emp emp);
}
