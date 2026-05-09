package com.rp.springcoredemo.common;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;


public class SwimCoach implements Coach  {

     public SwimCoach(){
         System.out.println("In Constructor:"+ getClass().getSimpleName());
     }

    @Override
    public String getDailyWorkout() {
        return "Do 1000m for Warm up";
    }
}
