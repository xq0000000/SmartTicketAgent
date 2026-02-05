package cn.wang.boot.smart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class SmartTicketAgentApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartTicketAgentApplication.class, args);
    }

}
