package com.sca.avaje.demo.controller;

import com.sca.avaje.demo.MyService;
import io.avaje.http.api.Controller;
import io.avaje.http.api.Get;
import io.avaje.jsonb.Json;

import java.util.List;

@Controller("/widgets")
public class WidgetController {
    private final MyService myService;

    public WidgetController(MyService myService) {
        this.myService = myService;
    }

    @Get("/{id}")
    Widget getById(int id) {
        return new Widget(id, "you got it" + myService.getMessage());
    }

    @Get()
    List<Widget> getAll() {
        return List.of(new Widget(1, "Rob"), new Widget(2, "Fi"));
    }

    @Json
    record Widget(int id, String name) {
    }

    ;
}
