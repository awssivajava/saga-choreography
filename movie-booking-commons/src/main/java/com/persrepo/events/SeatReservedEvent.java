package com.persrepo.events;

public record SeatReservedEvent(String bookingId, boolean reserved, long amount) {}