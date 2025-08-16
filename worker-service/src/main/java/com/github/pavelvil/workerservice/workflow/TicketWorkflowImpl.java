package com.github.pavelvil.workerservice.workflow;

import com.github.pavelvil.workerservice.activities.TicketActivities;
import io.temporal.activity.ActivityOptions;
import io.temporal.spring.boot.WorkflowImpl;
import io.temporal.workflow.Workflow;

import java.time.Duration;

@WorkflowImpl(workers = "ticket-worker")
public class TicketWorkflowImpl implements TicketWorkflow {

    private final TicketActivities activities = Workflow.newActivityStub(
            TicketActivities.class,
            ActivityOptions.newBuilder()
                    .setStartToCloseTimeout(Duration.ofSeconds(10))
                    .build()
    );

    private boolean paid = false;

    private String status = "NOT_STARTED";

    @Override
    public void bookTicket(String ticketId) {
        status = "RESERVING";
        activities.reserve(ticketId);
        status = "AWAITING_PAYMENT";

        Workflow.await(() -> paid);

        status = "FINALIZING";
        activities.finalizeBooking(ticketId);
        status = "COMPLETED";
    }

    @Override
    public void paymentReceived(boolean success) {
        this.paid = success;
    }

    @Override
    public String getStatus() {
        return status;
    }
}
