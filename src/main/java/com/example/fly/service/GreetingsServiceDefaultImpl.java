package com.example.fly.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class GreetingsServiceDefaultImpl implements GreetingsService {
    @Override
    public String getGreeting() {
        return "Hello";
    }


//
//@Component
//public class GreetingsServiceDefaultImpl implements GreetingsService {
//    private GreetingPreProcessor preProcessor;
//    @Autowired
//    public GreetingsServiceDefaultImpl(GreetingPreProcessor preProcessor) {
//        this.preProcessor = preProcessor;
//    }
//    @Override
//    public String getGreeting() {
//        return preProcessor.preprocess("Hello");
//    }
}
