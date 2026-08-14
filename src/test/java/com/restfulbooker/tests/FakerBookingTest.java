package com.restfulbooker.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.restfulbooker.pojo.BookingRequest;
import com.restfulbooker.pojo.BookingResponse;
import com.restfulbooker.services.BookingService;
import com.restfulbooker.testdata.FakerDataFactory;

public class FakerBookingTest {

	@Test
	public void createBookingUsingFakerData() {

		BookingRequest request = FakerDataFactory.createBooking();

		BookingService bookingService = new BookingService();

		BookingResponse response = bookingService.createBooking(request);

		Assert.assertNotNull(response);
		Assert.assertTrue(response.getBookingid() > 0);

		Assert.assertEquals(response.getBooking().getFirstname(), request.getFirstname());

		Assert.assertEquals(response.getBooking().getLastname(), request.getLastname());

		Assert.assertEquals(response.getBooking().getTotalprice(), request.getTotalprice());
		
	}
}