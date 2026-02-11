package com.example.demoJWT.config;

import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;



@Configuration
@EnableMethodSecurity

public class SecurityConfig {
    @Value("${jwt.secret}")
    private String secret;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{ 
        http
        .csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(auth -> auth
        .requestMatchers("/auth/**").permitAll()
        .anyRequest().authenticated())
        
        .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt ->
            jwt.decoder(jwtDecoder())
                .jwtAuthenticationConverter(jwtAuthenticationConverter()) //claims caracteristicas del usuario
         ));
        return http.build();

    }   
    
    @Bean
    public JwtDecoder jwtDecoder() {
       SecretKeySpec secretKey = new SecretKeySpec(secret.getBytes(), "HmacSHA256");
       return NimbusJwtDecoder.withSecretKey(secretKey).build();
    }

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtGrantedAuthoritiesConverter grantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter(); //TipoDeDato nombreVariable = new TipoDeDato(parámetrosDelConstructor);
        grantedAuthoritiesConverter.setAuthoritiesClaimName("roles"); // Claim en el JWT
        grantedAuthoritiesConverter.setAuthorityPrefix("ROLE_");       // Prefijo esperado por hasRole

        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(grantedAuthoritiesConverter);
        return jwtAuthenticationConverter;
    }
    }





    
      
        







    
