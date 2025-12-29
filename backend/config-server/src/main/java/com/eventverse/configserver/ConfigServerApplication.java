package com.eventverse.configserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class ConfigServerApplication {

    public static void main(String[] args) {
        // Forcer le profil native et le port pour éviter les problèmes Git
        System.setProperty("spring.profiles.active", "native");
        System.setProperty("server.port", "8888");
        SpringApplication.run(ConfigServerApplication.class, args);
    }
}

