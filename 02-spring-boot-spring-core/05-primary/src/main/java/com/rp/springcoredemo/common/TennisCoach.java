package com.rp.springcoredemo.common;


import org.springframework.stereotype.Component;

@Component
public class TennisCoach implements Coach{
    @Override
    public String getDailyWorkout() {
        return "Practice Your backhand valley";
    }
}
