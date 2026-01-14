package kr.co.kyobobook.aidemo2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class Aidemo2Application {

    public static void main(String[] args) {
        SpringApplication.run(Aidemo2Application.class, args);
    }

}
