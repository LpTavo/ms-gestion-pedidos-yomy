package com.yomy.pedidos.infrastructure.config;

import com.yomy.pedidos.domain.service.CalculadoraPedidoDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainBeanConfig {

    @Bean
    public CalculadoraPedidoDomainService calculadoraPedidoDomainService() {
        return new CalculadoraPedidoDomainService();
    }
}
