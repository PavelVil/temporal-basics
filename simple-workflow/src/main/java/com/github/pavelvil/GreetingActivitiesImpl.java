package com.github.pavelvil;

public class GreetingActivitiesImpl implements GreetingActivities {
    @Override
    public String composeGreeting(String name) {
        return "Привет, " + name + "!";
    }
}
