package com.persrepo.utils.mapper;

import com.persrepo.entity.Booking;
import com.persrepo.response.BookingResponse;

public class EntityToBookingResponseMapper {

    public static BookingResponse map(Booking booking) {
        return new BookingResponse(booking.getBookingCode(),
                booking.getStatus());
    }
}
