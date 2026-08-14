package com.restfulbooker.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.restfulbooker.pojo.BookingRequest;
import com.restfulbooker.services.BookingService;
import com.restfulbooker.utils.TokenManager;

public class PartialUpdateBookingTest {
	@Test
	public void partialUpdateBooking() {
		String token = TokenManager.getToken();
		BookingRequest bookingRequest = new BookingRequest();
		bookingRequest.setFirstname("Jim");

		BookingService bookingService = new BookingService();
		BookingRequest bookingRes = bookingService.partialUpdateBooking(12, bookingRequest,token);
		Assert.assertEquals("Jim", bookingRes.getFirstname());

	}
}
