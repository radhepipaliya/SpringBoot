package com.rp.springcoredemo;


import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach {

    @Override
    public String getDailyWorkout() {
        return "Practice Fast bowling for the 15 Minutes.";
    }
}
