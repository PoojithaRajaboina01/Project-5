package com.example;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 101;
    private String name = "Java Full Stack";
    private String dateOfCompletion = "2026-03-10";

    public Certification() {}

    @Override
    public String toString() {
        return "Certification [id=" + id + ", name=" + name + 
               ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}