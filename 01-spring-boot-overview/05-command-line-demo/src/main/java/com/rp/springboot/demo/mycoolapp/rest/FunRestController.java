package com.rp.springboot.demo.mycoolapp.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {

    // expose '/' that return "Hello World"

    @GetMapping("/")
    public String sayHello(){
        return "Hello World!!";
    }

    @GetMapping("/homepage")
    public String homePage(){
        return  "Home Page!!";
    }

    @GetMapping("/workout")
    public String workOut(){
        return  "Workout  Page!!";
    }

    @GetMapping("/demo")
    public String demo(){
        return  "demo  Page!!";
    }
}
