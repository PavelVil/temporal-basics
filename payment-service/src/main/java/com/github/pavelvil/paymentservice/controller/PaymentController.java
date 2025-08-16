package com.github.pavelvil.paymentservice.controller;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowStub;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/payments")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {

    private final WorkflowClient client;

    @PostMapping("/{id}/complete")
    public String completePayment(@PathVariable String id) {
        WorkflowStub stub = client.newUntypedWorkflowStub(id);
        stub.signal("paymentReceived", true);
        return "Payment received for ticket: " + id;
    }

}
