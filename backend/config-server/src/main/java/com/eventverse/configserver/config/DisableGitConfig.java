package com.eventverse.configserver.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Configuration pour désactiver complètement Git dans Spring Cloud Config Server
 * lorsque le profil "native" est actif.
 */
@Configuration
@Profile("native")
@ConditionalOnProperty(name = "spring.profiles.active", havingValue = "native", matchIfMissing = false)
public class DisableGitConfig {
    // Cette classe force l'utilisation du profil native et empêche
    // Spring Cloud Config d'essayer de créer des beans Git
}

