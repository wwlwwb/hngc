package com.henan.dms.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import javax.crypto.spec.SecretKeySpec;
import javax.xml.bind.DatatypeConverter;
import java.security.Key;
import java.util.Date;
import java.util.UUID;

/**
 * JWT 工具类 - 优化版
 */
public class JWTUtils {
    private static final long EXPIRATION_TIME = 60 * 60 * 1000; // 1小时过期
    private static final String SECRET = "DormitoryMS-JWT-Secret-Key-2025-Production";
    private static final Key SIGNING_KEY = new SecretKeySpec(
            DatatypeConverter.parseBase64Binary(
                    DatatypeConverter.printBase64Binary(SECRET.getBytes())
            ), SignatureAlgorithm.HS256.getJcaName()
    );

    /**
     * 生成JWT Token
     */
    public static String getToken(Integer userId, String userName) {
        JwtBuilder builder = Jwts.builder();
        return builder.setHeaderParam("typ", "JWT")
                .setHeaderParam("alg", "HS256")
                .claim("username", userName)
                .claim("userid", userId)
                .claim("role", "user")
                .setSubject(userName)
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .setId(UUID.randomUUID().toString())
                .signWith(SignatureAlgorithm.HS256, SIGNING_KEY)
                .compact();
    }

    /**
     * 解析JWT Token
     */
    public static Claims parseToken(String token) {
        JwtParser parser = Jwts.parser();
        return parser.setSigningKey(SIGNING_KEY).parseClaimsJws(token).getBody();
    }

    /**
     * 验证Token是否有效
     */
    public static boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
