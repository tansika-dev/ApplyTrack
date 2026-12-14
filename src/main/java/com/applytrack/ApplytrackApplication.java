
package com.applytrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
    "com.applytrack",
    "config",
    "controller",
    "service"
})

@EntityScan(basePackages = "entity")

@EnableJpaRepositories(basePackages = "repository")

public class ApplytrackApplication {

    public static void main(String[] args) {

        SpringApplication.run(ApplytrackApplication.class, args);

    }
}
