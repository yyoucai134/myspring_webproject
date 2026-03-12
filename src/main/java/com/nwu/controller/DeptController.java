package com.nwu.controller;

import com.nwu.anno.Log;
import com.nwu.aop.logAespect;
import com.nwu.pojo.Dept;
import com.nwu.pojo.Result;
import com.nwu.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class DeptController {

    private static Logger log= LoggerFactory.getLogger(DeptController.class);

    @Autowired
    private DeptService deptService;
    @Autowired
    private logAespect logAespect;

    //@RequestMapping(value="/depts",method= RequestMethod.GET)
    @GetMapping("/depts")
    public Result list(){
        log.info("查询到全部部门数据");

        //利用Service查询部门数据
        List<Dept> deptList=deptService.list();
        return Result.success(deptList);
    }

    //删除部门数据
    @Log
    @DeleteMapping("/depts/{id}")
    public Result delete(@PathVariable Integer id){
        log.info("已删除该部门数据");

        //利用Service删除部门数据
        deptService.delete(id);
        return Result.success();
    }

    //新增部门数据
    @Log
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept){
        log.info("已添加新部门数据: ");

        //利用Service添加部门数据
        deptService.add(dept);
        return Result.success();
    }

    //根据ID查询部门数据
    @GetMapping("/depts/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("根据id："+id+"查询到的部门数据为：");

        //利用Service根据id查询部门数据
        Dept deptById=deptService.getById(id);
        return Result.success(deptById);
    }

    //修改部门数据
    @Log
    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept){
        log.info("已修改部门数据为："+dept);

        //利用Service修改部门数据
        deptService.update(dept);
        return Result.success(dept);
    }
}
