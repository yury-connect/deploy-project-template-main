package com.itm.space.demodeploy;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.itm.space.demodeploy.http.TelegramSender;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.PostMapping;

@SpringBootApplication
public class DemoDeployApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(DemoDeployApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

    }
}
