package com.rcid.test.prices.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "com.rcid.test")
@EntityScan(basePackages = "com.rcid.test.prices.infra.h2.entity")
@EnableJpaRepositories(basePackages = "com.rcid.test.prices.infra.h2.repository")
public class PriceApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(PriceApiApplication.class, args);
    }
}

