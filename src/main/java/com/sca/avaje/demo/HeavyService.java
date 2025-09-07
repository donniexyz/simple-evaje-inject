package com.sca.avaje.demo;

import jakarta.inject.Singleton;

@Singleton
public class HeavyService {
    public HeavyService() {
        System.out.println("HeavyService has been constructed.");
    }

    public String getStatus() {
        return "I am ready.";
    }
}