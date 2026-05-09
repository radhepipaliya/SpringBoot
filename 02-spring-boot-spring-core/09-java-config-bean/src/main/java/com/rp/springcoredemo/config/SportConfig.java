package com.rp.springcoredemo.config;


import com.rp.springcoredemo.common.Coach;
import com.rp.springcoredemo.common.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {

        @Bean
        public Coach swimCoah(){
            return new SwimCoach();
        }
 }