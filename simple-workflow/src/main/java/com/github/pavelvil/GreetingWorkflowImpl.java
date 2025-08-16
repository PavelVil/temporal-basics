package com.github.pavelvil;

import io.temporal.activity.ActivityOptions;
import io.temporal.workflow.Workflow;
import org.slf4j.Logger;

import java.time.Duration;

public class GreetingWorkflowImpl implements GreetingWorkflow {

    private static final Logger logger = Workflow.getLogger(GreetingWorkflowImpl.class);

    private final GreetingActivities activities = Workflow.newActivityStub(
            GreetingActivities.class,
            ActivityOptions.newBuilder()
                    .setStartToCloseTimeout(Duration.ofSeconds(5))
                    .build()
    );

    @Override
    public String getGreeting(String name) {
        logger.info("BEFORE ACTIVITY");
        String greet = activities.composeGreeting(name);
        logger.info("Greeting from workflow: {}", greet);

        return greet;
    }
}
