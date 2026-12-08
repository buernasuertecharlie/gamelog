package com.gamelog.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan

public class GamelogApplication {

    public static void main(String[] args) {

        SpringApplication.run(GamelogApplication.class, args);
    }
}
