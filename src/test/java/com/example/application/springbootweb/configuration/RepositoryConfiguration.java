package com.example.application.springbootweb.configuration;

import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableAutoConfiguration
@EntityScan(basePackages = {"com.example.application.springbootweb.domain"})
@EnableJpaRepositories(basePackages = {"com.example.application.springbootweb.repositories"})
@EnableTransactionManagement
public class RepositoryConfiguration {
}
