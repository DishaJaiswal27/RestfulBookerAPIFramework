package com.restfulbooker.tests;

import org.testng.annotations.Test;

import com.restfulbooker.assertions.BookingAssertion;
import com.restfulbooker.pojo.BookingDates;
import com.restfulbooker.pojo.BookingRequest;
import com.restfulbooker.services.BookingService;
import com.restfulbooker.utils.TokenManager;

public class UpdateBookingTest {
	
	@Test
	public void updateBooking() {
		String token = TokenManager.getToken();
		BookingRequest bookingRequest = new BookingRequest();
		bookingRequest.setFirstname("Disha");
		bookingRequest.setLastname("Arora");
		bookingRequest.setTotalprice(112);
		bookingRequest.setDepositpaid(true);
		bookingRequest.setAdditionalneeds("Lunch");
		BookingDates bookingDates = new BookingDates();
		bookingDates.setCheckin("2018-01-01");
		bookingDates.setCheckout("2020-12-12");
		bookingRequest.setBookingdates(bookingDates);

		BookingService bookingService = new BookingService();
		BookingRequest bookingRes =  bookingService.updateBooking(12, bookingRequest,token);
		BookingAssertion.verifyBooking(
		        bookingRes,
		        bookingRequest);
	}
}
