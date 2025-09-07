package com.sca.avaje.demo;

import io.avaje.inject.BeanScope;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class MainApp {
    public static void main(String[] args) {
        // Use BeanScope to retrieve a managed bean
        try (BeanScope beanScope = BeanScope.builder().build()) {

            MyService myService = beanScope.get(MyService.class);
            log.info(myService.getMessage());

            log.info("Application starting up.");
            MyClient client = beanScope.get(MyClient.class);

            // HeavyService is NOT constructed at this point.
            // It will be constructed only when get() is called.

            log.info("Calling doWork() on client...");
            client.doWork();
        }
    }
}