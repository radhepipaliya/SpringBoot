package com.rp.springcoredemo.common;



import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach {

    public CricketCoach(){
        System.out.println("In Constructor:" +getClass().getSimpleName());
    }

    //define init method
    @PostConstruct
    public void doMyStartup(){
        System.out.println("I do my Startup: "+getClass().getSimpleName());
    }

    //define destroy method
    @PreDestroy
    public void doMyDestroyStuff(){
        System.out.println("I do my Destroy: "+ getClass().getSimpleName());
    }


    @Override
    public String getDailyWorkout() {
        return "Practice Fast bowling for the 15 Minutes ";
    }
}
