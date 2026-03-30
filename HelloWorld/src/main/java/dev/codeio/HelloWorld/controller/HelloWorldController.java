package dev.codeio.HelloWorld.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// When an api calls/hit from the client to server this controller has the control logic//Controls what the endpoint will do.
//Controller should control what should happen in the API
//Endpoint will only work if it has the rest controller annotation
@RestController
@RequestMapping("/api/v1")
public class HelloWorldController {
    //Type of request
    @GetMapping("/h")
//inside param is endpoint

    //normal method
    String sayHelloWorld() {
        return "Hello World!";
    }

    @GetMapping("/name")
    String sayName() {
        return "Hi Users";
    }
    //REST-Representational State Transfer(Framework) guidelines for api in other word
    // (helps to communicate btw server and client)
}
