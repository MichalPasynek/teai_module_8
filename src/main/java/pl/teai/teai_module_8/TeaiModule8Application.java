package pl.teai.teai_module_8;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TeaiModule8Application {

    public static void main(String[] args) {
        SpringApplication.run(TeaiModule8Application.class, args);
    }

}
