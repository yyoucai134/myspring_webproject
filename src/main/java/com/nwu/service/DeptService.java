package com.nwu.service;

import com.nwu.pojo.Dept;

import java.util.List;

public interface DeptService {
    //查询全部部门数据
    public List<Dept> list();

    //删除部门数据
    public void delete(Integer id);

    //添加新部门数据
    public void add(Dept dept);

    //根据id查询部门数据
    public Dept getById(Integer id);

    //修改部门数据
    public void update(Dept dept);

}
