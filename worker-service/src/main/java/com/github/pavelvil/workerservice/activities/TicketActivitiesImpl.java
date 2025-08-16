package com.github.pavelvil.workerservice.activities;

import io.temporal.spring.boot.ActivityImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@ActivityImpl(workers = "ticket-worker")
@RequiredArgsConstructor
@Slf4j
public class TicketActivitiesImpl implements TicketActivities {

    private final RestTemplate restTemplate;

    @Value("${app.ticket-service.url}")
    private String ticketServiceUrl;

    @Override
    public void reserve(String ticketId) {
        String url = ticketServiceUrl + "/" + ticketId + "/reserve";
        var response = restTemplate.postForObject(url, null, String.class);
        log.info("Response from reserve: {}", response);
        log.info("{} reserved via ticket-service", "Ticket: " + ticketId);
    }

    @Override
    public void finalizeBooking(String ticketId) {
        String url = ticketServiceUrl + "/" + ticketId + "/finalize";
        var response = restTemplate.postForObject(url, null, String.class);

        log.info("Response from finalize: {}", response);
        log.info("{} finalized via ticket-service", "Ticket: " + ticketId);
    }
}
