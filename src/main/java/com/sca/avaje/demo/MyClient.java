package com.sca.avaje.demo;

import jakarta.inject.Inject;
import jakarta.inject.Provider;
import jakarta.inject.Singleton;
import lombok.Getter;

@Singleton
public class MyClient {

    @Getter
    private final Provider<HeavyService> heavyServiceProvider;

    @Inject
    public MyClient(Provider<HeavyService> heavyServiceProvider) {
        this.heavyServiceProvider = heavyServiceProvider;
        System.out.println("MyClient has been constructed, but HeavyService has not.");
    }

    public void doWork() {
        System.out.println("Getting HeavyService...");
        HeavyService service = heavyServiceProvider.get();
        System.out.println("Status: " + service.getStatus());
    }
}