package com.nwu.filter;

import com.alibaba.fastjson.JSONObject;
import com.nwu.pojo.Result;
import com.nwu.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.io.IOException;

@Slf4j
@WebFilter(urlPatterns="/*")
public class LoginCheckFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws ServletException, IOException {
        //获取请求的url
        HttpServletRequest req=(HttpServletRequest)request;
        HttpServletResponse res=(HttpServletResponse)response;

       String url = req.getRequestURL().toString();

       //判断此请求是否为登录
       if(url.contains("login")){
           chain.doFilter(request,response);
           return;
       }

       //判断请求中是否含有令牌，没有令牌则返回错误信息
       String jwt=req.getHeader("token");
       if(!StringUtils.hasLength(jwt)){
           log.info("请求头token为空，返回未登录的信息");

           Result error=Result.error("NOT_LOGIN");
           String s=JSONObject.toJSONString(error);
           res.getWriter().write(s);
           return;
       }

       //判断令牌是否有效也就是解析令牌
       try {
           Claims claims = JwtUtils.parseJWT(jwt);
       }catch (Exception e){
           e.printStackTrace();
           log.info("解析令牌失败");
           Result error=Result.error("NOT_LOGIN");
           String s=JSONObject.toJSONString(error);
           res.getWriter().write(s);
           return;
       }

       //令牌有效则放行，响应页面
        //放行操作
        log.info("令牌合法");
        chain.doFilter(request,response);
    }
}
