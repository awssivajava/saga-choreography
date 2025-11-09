package com.persrepo.events;

public record BookingPaymentEvent(String bookingId, boolean paymentCompleted, long amount) {
}
