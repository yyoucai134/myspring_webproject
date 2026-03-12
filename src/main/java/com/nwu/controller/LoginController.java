package com.nwu.controller;

import com.nwu.pojo.Emp;
import com.nwu.pojo.Result;
import com.nwu.service.EmpService;
import com.nwu.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
public class LoginController {
    @Autowired
    private EmpService empService;
    @PostMapping("/login")
    public Result login(@RequestBody Emp emp){
        log.info("用户已登录");
        //利用Service进行用户登录功能

        Emp e=empService.login(emp);

        //登陆成功则生成并下发令牌
        if(e!=null){
            Map<String,Object> map=new HashMap<>();
            map.put("id",e.getId());
            map.put("name",e.getName());
            map.put("password",e.getPassword());
            String jwt= JwtUtils.generateJwt(map);//jwt包含当前登录的员工的信息
            return Result.success(jwt);
        }
        //登陆失败，则返回错误信息
        return Result.error("用户名或密码错误");
    }

}
