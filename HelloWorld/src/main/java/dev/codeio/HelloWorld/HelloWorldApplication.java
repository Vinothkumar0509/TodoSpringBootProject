package dev.codeio.HelloWorld;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//Starting point of the application
@SpringBootApplication
public class HelloWorldApplication {

    public static void main(String[] args) {
        //calling run function
        SpringApplication.run(HelloWorldApplication.class, args);
    }

}
