package org.example.settleflowbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class SettleflowBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(SettleflowBackendApplication.class, args);
    }

}
