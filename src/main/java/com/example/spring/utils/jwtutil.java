package com.example.spring.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties;

import java.util.Date;

public class jwtutil {
    // 7天过期（单位：秒，604800 = 7*24*60*60）
    private static long expire = 604800;
    // 32位密钥
    private static String secret = "abcdfghiabcdfghiabcdfghiabcdfghi";

    // 生成token
    public static String generateToken(String username) {
        Date now = new Date();
        Date expiration = new Date(now.getTime() + 1000 * expire);
        return Jwts.builder()
                .setHeaderParam("type", "JWT")  // 设置头部参数
                .setSubject(username)  // 设置主题（存储用户名）
                .setIssuedAt(now)  // 设置签发时间
                .setExpiration(expiration)  // 设置过期时间
                .signWith(SignatureAlgorithm.HS512, secret)  // 使用HS512算法签名
                .compact();  // 压缩生成最终Token
    }

    // 解析token
    public static Claims getClaimsByToken(String token) {
        return Jwts.parser()
                .setSigningKey(secret)  // 设置签名密钥
                .parseClaimsJws(token)  // 解析Token
                .getBody();  // 获取载荷信息
    }
}
