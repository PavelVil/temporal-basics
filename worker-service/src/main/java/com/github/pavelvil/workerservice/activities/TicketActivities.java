package com.github.pavelvil.workerservice.activities;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

@ActivityInterface
public interface TicketActivities {
    @ActivityMethod
    void reserve(String ticketId);

    @ActivityMethod
    void finalizeBooking(String ticketId);
}
