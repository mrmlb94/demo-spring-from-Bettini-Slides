package com.example.fly;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;
@Controller
public class GreetingsWebController3 {
    // injected value through a property
    @Value("${welcome.message:World!}")
    private String welcomeMessage;
    @RequestMapping("/")
    public String welcome(Map<String, Object> model) {
        model.put("message", welcomeMessage);
        return "index";
    }
}