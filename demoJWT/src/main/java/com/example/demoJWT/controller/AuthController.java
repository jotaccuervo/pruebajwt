package com.example.demoJWT.controller;
import java.security.Key;
import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demoJWT.model.UserCredentials;
import io.jsonwebtoken.security.Keys;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import io.jsonwebtoken.Jwts;
import java.util.Date;
@RestController
@RequestMapping("/auth")

public class AuthController {
    private static final String SECRET = "supersecretkeysupersecretkey123456";
    private static final long EXPIRATION_TIME = 3600000; // 1 hora
    private final Key secretKey = Keys.hmacShaKeyFor(SECRET.getBytes());

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserCredentials creds) {
        if ("user".equals(creds.getUsername()) && "password".equals(creds.getPassword())) {
            String token = Jwts.builder()
                .setSubject(creds.getUsername())
                .claim("roles", List.of("USER"))
                .setIssuedAt(new Date())    
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(secretKey)
                .compact();
            return ResponseEntity.ok(token);
        } else {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    
    }
    








    
}
