package com.nwu;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

//@SpringBootTest
class MyspringWebprojectApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    public void testGenJWt(){
        Map<String,Object> map = new HashMap<>();
        map.put("id",1);
        map.put("username","jinyong");
        String jwt=Jwts.builder().signWith(SignatureAlgorithm.HS256,"itheima")//签名算法设置
                .setClaims(map)//自定义存储的数据内容
                .setExpiration(new Date(System.currentTimeMillis()+3600*100))//设置令牌的有效期为一个小时
                .compact();
        System.out.println(jwt);
    }


    @Test
    public void testParseJwt(){
        Claims claims=Jwts.parser()
                .setSigningKey("itheima")
                .parseClaimsJws("eyJhbGciOiJIUzI1NiJ9.eyJwYXNzd29yZCI6IjEyMzQ1NiIsIm5hbWUiOiLph5HlurgiLCJpZCI6MSwiZXhwIjoxNzczMTY4NTkwfQ.hABPZfVBM0Z8iQdDUBGT8A5gaDJPNlwErMqVzi_25f0")
                .getBody();
        System.out.println(claims);
    }

}
