package com.sca.avaje.demo;

import jakarta.inject.Singleton;

@Singleton
public class MyServiceImpl implements MyService {
    @Override
    public String getMessage() {
        return "Hello from MyServiceImpl!";
    }
}