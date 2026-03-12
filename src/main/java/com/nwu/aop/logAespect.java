package com.nwu.aop;

import com.alibaba.fastjson.JSONObject;
import com.nwu.mapper.OperateLogMapper;
import com.nwu.pojo.OperateLog;
import com.nwu.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Component
@Aspect
public class logAespect {
    @Autowired
    private HttpServletRequest request;
    @Autowired
    private OperateLogMapper operateLogMapper;

    @Autowired
    private OperateLogMapper operateLogmapper;

    @Around("@annotation(com.nwu.anno.Log)")
    public Object recordLog(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {

        long begin=System.currentTimeMillis();

        //从令牌中获取登录员工的id
        String jwt=request.getHeader("token");
        Claims claims= JwtUtils.parseJWT(jwt);
        Integer operator_user=(Integer)claims.get("id");

        //获取当前时间
        LocalDateTime now=LocalDateTime.now();

        //获取操作类名
        String class_name=proceedingJoinPoint.getTarget().getClass().getName();
        //获取方法名
        String method_name=proceedingJoinPoint.getSignature().getName();

        //获取操作参数
        Object[] args=proceedingJoinPoint.getArgs();
        String methodargs=Arrays.toString(args);

        Object result=proceedingJoinPoint.proceed();
        //获取方法执行的返回值
        String return_value=JSONObject.toJSONString(result);

        //操作耗时
        long end=System.currentTimeMillis();
        long cost=end-begin;

        OperateLog operateLog=new OperateLog(null,operator_user,now,class_name,method_name,methodargs,return_value,cost);
        operateLogmapper.insert(operateLog);
        return result;
    }
}
