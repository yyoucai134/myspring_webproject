package com.nwu.controller;

import com.nwu.pojo.Emp;
import com.nwu.pojo.PageBean;
import com.nwu.pojo.Result;
import com.nwu.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@RestController
public class EmpController {
    private static Logger log= LoggerFactory.getLogger(EmpController.class);

    //注入
    @Autowired
    private EmpService empService;

    //查询全部员工数据信息，分页查询(设置默认值)
    //有一个分查询的插件叫做PageHelper可以简化Mapper里的操作
    //只用查询全部的记录数据就行，用这个插件设置分页参数和获取总数还有页面所需展示的记录列表
    @GetMapping("/emps")
    public Result getEmps(Integer page, Integer pageSize,
                          String name, Short gender,
                          @DateTimeFormat(pattern="yyyy-MM-dd")LocalDate begin,
                          @DateTimeFormat(pattern="yyyy-MM-dd")LocalDate end){
        if(page==null){page=1;}
        if(pageSize==null){pageSize=10;}
        log.info("已查询到全部员工数据，并分页展示，参数：{},{},{},{},{},{}",
                page,pageSize,name,gender,begin,end);

        //利用Service查询全部员工数据
        PageBean empList=empService.list(page,pageSize,name,gender,begin,end);
        return Result.success(empList);
    }

    //批量删除员工
    @DeleteMapping("/emps/{ids}")
    public Result delete(@PathVariable Integer[] ids){
        log.info("已删除id为："+ Arrays.toString(ids)+"的员工数据");

        //利用Service删除员工信息
        empService.delete(ids);
        return Result.success();
    }

    //新增员工数据
    @PostMapping("/emps")
    public Result add(@RequestBody Emp emp){
        log.info("已添加新员工");

        //利用Service添加员工信息
        empService.add(emp);
        return Result.success();
    }

    //根据id查询员工数据信息
    @GetMapping("/emps/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("已查询到id为"+id+"的员工数据信息");

        //利用Service查询员工数据信息
        Emp empById=empService.getById(id);
        return Result.success(empById);
    }
    //修改员工数据信息
    @PutMapping("/emps")
    public Result update(@RequestBody Emp emp){
        log.info("已成功修改员工数据信息");

        //利用Service修改员工数据信息
        empService.update(emp);
        return Result.success();
    }
}
