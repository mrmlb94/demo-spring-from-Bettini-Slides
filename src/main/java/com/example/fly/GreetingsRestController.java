package com.example.fly;

import com.example.fly.service.GreetingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//@RestController
//public class GreetingsRestController {
//
//    @GetMapping("/hi")
//    public String greeting() {
//
//        return "Hi there !!";
//    }

@RestController
public class GreetingsRestController {
    private final GreetingsService greetingsService;
    @Autowired
    public GreetingsRestController(GreetingsService greetingsService) {
        this.greetingsService = greetingsService;
    }
    @GetMapping("/hi")
    public String sayHi() {
        return greetingsService.getGreeting();
    }
}
