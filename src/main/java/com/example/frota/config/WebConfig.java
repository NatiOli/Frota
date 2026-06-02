package com.example.frota.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// TOPICO 3: Registra o interceptor de API Key
// Em desenvolvimento: rotas web liberadas, apenas /api/** protegido
// Em producao: remover os excludePathPatterns das rotas web
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private ApiKeyInterceptor apiKeyInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(apiKeyInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        // Recursos estaticos
                        "/css/**", "/js/**", "/img/**", "/webjars/**",
                        // Favicon
                        "/favicon.ico",
                        // H2 console
                        "/h2-console/**",
                        // Actuator
                        "/actuator/**",
                        // Pagina de erro
                        "/error",
                        // Rotas da interface web (Thymeleaf)
                        "/caminhao", "/caminhao/**",
                        "/marca", "/marca/**",
                        "/cliente", "/cliente/**",
                        "/manutencao", "/manutencao/**",
                        "/caixa", "/caixa/**",
                        "/home", "/home/**"
                );
    }
}
