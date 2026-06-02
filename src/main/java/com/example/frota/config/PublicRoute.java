package com.example.frota.config;

import java.lang.annotation.*;

// TOPICO 3: Anotacao para liberar rotas do filtro de API Key
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface PublicRoute {}
