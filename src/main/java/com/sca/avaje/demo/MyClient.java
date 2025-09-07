package com.sca.avaje.demo;

import jakarta.inject.Inject;
import jakarta.inject.Provider;
import jakarta.inject.Singleton;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@Singleton
@Slf4j
public class MyClient {

    @Getter
    private final Provider<HeavyService> heavyServiceProvider;

    @Inject
    public MyClient(Provider<HeavyService> heavyServiceProvider) {
        this.heavyServiceProvider = heavyServiceProvider;
        log.info("MyClient has been constructed, but HeavyService has not.");
    }

    public void doWork() {
        log.info("Getting HeavyService...");
        HeavyService service = heavyServiceProvider.get();
        log.info("Status: " + service.getStatus());
    }
}