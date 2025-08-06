package com.testrocket.library_system_rocket;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.testrocket.library_system_rocket.persistance.repository")
public class LibrarySystemRocketApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibrarySystemRocketApplication.class, args);
    }

}
