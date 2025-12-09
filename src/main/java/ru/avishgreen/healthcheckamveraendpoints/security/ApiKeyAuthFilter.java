package ru.avishgreen.healthcheckamveraendpoints.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class ApiKeyAuthFilter extends OncePerRequestFilter {

    @Value("${healthCheckAPIKey}") // Инжектируем API-ключ из конфигурации
    private String apiKey;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // Проверяем, есть ли заголовок "X-API-KEY"
        String requestApiKey = request.getHeader("X-API-KEY");

        // Если ключ отсутствует или не совпадает с ожидаемым
        if (requestApiKey == null || !requestApiKey.equals(apiKey)) {
            // Если запрос идет к /api/v1/healthcheck, и ключ неверный, возвращаем 401 Unauthorized
            // Иначе, если это другой незащищенный эндпоинт, пропускаем дальше (если нужно)
            if (request.getRequestURI().startsWith("/api/v1/")) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401 Unauthorized
                response.getWriter().write("Invalid API Key");
                return;
            }
        } else {
            // Если ключ валиден, создаем объект аутентификации и помещаем его в SecurityContext
            // AuthorityUtils.NO_AUTHORITIES означает, что у пользователя нет специфических ролей
            Authentication authentication = new ApiKeyAuthentication(requestApiKey,
                    AuthorityUtils.NO_AUTHORITIES);
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }

        // Передаем запрос дальше по цепочке фильтров
        filterChain.doFilter(request, response);
    }

    // Класс для представления аутентификации по API-ключу
    static class ApiKeyAuthentication implements Authentication {
        private final String apiKey;
        private final java.util.Collection<? extends org.springframework.security.core.GrantedAuthority> authorities;
        private boolean authenticated = true;

        public ApiKeyAuthentication(String apiKey, java.util.Collection<? extends org.springframework.security.core.GrantedAuthority> authorities) {
            this.apiKey = apiKey;
            this.authorities = authorities;
        }

        @Override
        public java.util.Collection<? extends org.springframework.security.core.GrantedAuthority> getAuthorities() {
            return authorities;
        }

        @Override
        public Object getCredentials() {
            return null; // Учетные данные (сам ключ) не должны быть доступны после аутентификации
        }

        @Override
        public Object getDetails() {
            return null;
        }

        @Override
        public Object getPrincipal() {
            return apiKey; // В качестве principal можно использовать сам ключ или его часть
        }

        @Override
        public boolean isAuthenticated() {
            return authenticated;
        }

        @Override
        public void setAuthenticated(boolean isAuthenticated) throws IllegalArgumentException {
            this.authenticated = isAuthenticated;
        }

        @Override
        public String getName() {
            return apiKey;
        }
    }
}