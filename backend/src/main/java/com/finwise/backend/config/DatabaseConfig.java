package com.finwise.backend.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;

import javax.sql.DataSource;

@Configuration
public class DatabaseConfig {
    
    // Additional configuration can be added here if needed
    
    @Configuration
    @Profile("mysql")
    static class MySQLConfig {
        // MySQL specific configuration if needed
    }
    
    @Configuration
    @Profile("h2")
    static class H2Config {
        // H2 specific configuration if needed
    }
}
