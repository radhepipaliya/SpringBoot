package com.rp.springboot.demo.mycoolapp.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {

    //inject properties for: coach.name and team.name

    @Value("${coach.name}")
    private String coachName;

    @Value("${team.name}")
    private String teamName;

    //expose new endpoint for "Team info"

    @GetMapping("/teaminfo")
    public String getTeamInfo(){
        return "Coach Name " + coachName + "\n Team Name:" +teamName;
    }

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
