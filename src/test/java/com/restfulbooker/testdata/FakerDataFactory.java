package com.restfulbooker.testdata;

import com.restfulbooker.pojo.BookingDates;
import com.restfulbooker.pojo.BookingRequest;
import com.restfulbooker.utils.FakerUtil;

public class FakerDataFactory {

    private FakerDataFactory() {
    }

    public static BookingRequest createBooking() {

        BookingRequest request = new BookingRequest();

        request.setFirstname(FakerUtil.getFirstName());
        request.setLastname(FakerUtil.getLastName());
        request.setTotalprice(FakerUtil.getPrice());
        request.setDepositpaid(true);
        request.setAdditionalneeds(FakerUtil.getAdditionalNeeds());

        BookingDates dates = new BookingDates();
        dates.setCheckin("2018-01-01");
        dates.setCheckout("2020-12-12");

        request.setBookingdates(dates);

        return request;
    }
}