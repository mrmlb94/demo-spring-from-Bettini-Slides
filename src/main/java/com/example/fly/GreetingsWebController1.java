package com.example.fly;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;




@Controller
public class GreetingsWebController1 {
    @RequestMapping("/msg")
    public String welcome(Map<String, Object> model) {
        model.put("msg", "Hello World! it is not null");
        return "index";
    }








}


