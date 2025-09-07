package com.sca.avaje.demo;

import io.avaje.inject.BeanScope;

public class MainApp {
    public static void main(String[] args) {
        // Use BeanScope to retrieve a managed bean
        try (BeanScope beanScope = BeanScope.builder().build()) {

            MyService myService = beanScope.get(MyService.class);
            System.out.println(myService.getMessage());

            System.out.println("Application starting up.");
            MyClient client = beanScope.get(MyClient.class);

            // HeavyService is NOT constructed at this point.
            // It will be constructed only when get() is called.

            System.out.println("Calling doWork() on client...");
            client.doWork();
        }
    }
}