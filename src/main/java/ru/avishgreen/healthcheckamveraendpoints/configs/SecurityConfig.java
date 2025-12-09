package ru.avishgreen.healthcheckamveraendpoints.configs;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter; // Импортируем для указания порядка фильтров
import ru.avishgreen.healthcheckamveraendpoints.security.ApiKeyAuthFilter; // Импортируем ваш фильтр

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    // Инжектируем наш фильтр
    private final ApiKeyAuthFilter apiKeyAuthFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Отключаем CSRF для API (если не используете сессии)
                .sessionManagement(sm -> sm.sessionCreationPolicy(org.springframework.security.config.http.SessionCreationPolicy.STATELESS)) // Важно для API-ключей/токенов
                .authorizeHttpRequests(authorize -> authorize
                        // Разрешаем /api/v1/healthcheck только с валидным API-ключом
                        .requestMatchers(
                                "/api/v1/healthcheck",
                                "/api/v1/ping").authenticated()
                        // Все остальные запросы разрешаем без аутентификации (если это тестовое или публичное API)
                        .anyRequest().permitAll()
                )
                // Добавляем наш фильтр перед стандартным UsernamePasswordAuthenticationFilter
                .addFilterBefore(apiKeyAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}