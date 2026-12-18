package com.elias.springboot.calendar.interceptor.springboot_calender;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class AppConfig implements WebMvcConfigurer {

    private final HandlerInterceptor calendarInterceptor;

    public AppConfig(@Qualifier("calendarInterceptor") HandlerInterceptor calendarInterceptor) {
        this.calendarInterceptor = calendarInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(calendarInterceptor).addPathPatterns("/**");
    }
}