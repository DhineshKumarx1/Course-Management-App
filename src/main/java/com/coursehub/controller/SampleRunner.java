package com.coursehub.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleRunner {

    @GetMapping
    public String show(){
        return "HI EveryOne";
    }

}
