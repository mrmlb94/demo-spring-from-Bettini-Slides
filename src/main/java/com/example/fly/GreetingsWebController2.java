package com.example.fly;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

@Controller
public class GreetingsWebController2 {
    @RequestMapping("/commongirl")
    public String commongirl(Map<String, Object> model) {
        model.put("commongirl", "Girls love this car ! ");
        return "commongirl";
    }
}