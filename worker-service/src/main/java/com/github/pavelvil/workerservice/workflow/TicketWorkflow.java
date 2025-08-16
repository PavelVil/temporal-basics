package com.github.pavelvil.workerservice.workflow;

import io.temporal.workflow.QueryMethod;
import io.temporal.workflow.SignalMethod;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface TicketWorkflow {

    @WorkflowMethod
    void bookTicket(String ticketId);

    @SignalMethod(name = "paymentReceived")
    void paymentReceived(boolean success);

    @QueryMethod
    String getStatus();

}
