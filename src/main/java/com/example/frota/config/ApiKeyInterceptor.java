package com.example.frota.config;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

// TOPICO 3: Interceptor que valida a chave de API
// As chaves vem do application.properties (ou Vault em producao)
@Component
public class ApiKeyInterceptor implements HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(ApiKeyInterceptor.class);

    // TOPICO 3: Injetado do properties — em producao viria do HashiCorp Vault
    @Value("${api.chaves-validas}")
    private String chavesConfig;

    private Set<String> chavesValidas;

    @PostConstruct
    public void init() {
        chavesValidas = new HashSet<>(Arrays.asList(chavesConfig.split(",")));
        log.info("[API KEY] {} chaves validas carregadas", chavesValidas.size());
    }

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        // Libera recursos estaticos (CSS, JS, imagens)
        String uri = request.getRequestURI();
        if (uri.startsWith("/css/") || uri.startsWith("/js/") || uri.startsWith("/img/")) {
            return true;
        }

        // TOPICO 3: Rotas marcadas com @PublicRoute nao precisam de chave
        if (handler instanceof HandlerMethod hm &&
                hm.getMethodAnnotation(PublicRoute.class) != null) {
            return true;
        }

        String apiKey = request.getHeader("X-API-KEY");
        if (apiKey == null || !chavesValidas.contains(apiKey.trim())) {
            log.warn("[API KEY] Chave invalida ou ausente. URI={}, IP={}",
                    uri, request.getRemoteAddr());
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"erro\":\"Chave API invalida ou ausente\","
                    + "\"dica\":\"Adicione o header X-API-KEY com valor valido\"}");
            return false;
        }

        log.debug("[API KEY] Acesso autorizado. URI={}", uri);
        return true;
    }
}
