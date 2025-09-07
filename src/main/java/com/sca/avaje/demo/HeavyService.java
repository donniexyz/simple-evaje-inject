package com.sca.avaje.demo;

import jakarta.inject.Singleton;
import lombok.extern.slf4j.Slf4j;

@Singleton
@Slf4j
public class HeavyService {
    public HeavyService() {
        log.info("HeavyService has been constructed.");
    }

    public String getStatus() {
        return "I am ready.";
    }
}