package com.github.pavelvil.workerservice.controller;

import com.github.pavelvil.workerservice.workflow.TicketWorkflow;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tickets")
@RequiredArgsConstructor
public class BookingController {

    private final WorkflowClient client;

    @PostMapping("/{id}/book")
    public String bookTicket(@PathVariable String id) {
        TicketWorkflow workflow = client.newWorkflowStub(
                TicketWorkflow.class,
                WorkflowOptions.newBuilder()
                        .setTaskQueue("TICKET_TASK_QUEUE")
                        .setWorkflowId(id)
                        .build()
        );
        WorkflowClient.start(workflow::bookTicket, id);
        return "Booking started for ticket: " + id;
    }

    @GetMapping("/{id}/status")
    public String getStatus(@PathVariable String id) {
        TicketWorkflow stub = client.newWorkflowStub(TicketWorkflow.class, id);
        return stub.getStatus();
    }

}
