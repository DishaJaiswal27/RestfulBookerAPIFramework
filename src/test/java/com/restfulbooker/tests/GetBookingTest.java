package com.restfulbooker.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.restfulbooker.assertions.BookingAssertion;
import com.restfulbooker.pojo.BookingRequest;
import com.restfulbooker.pojo.BookingResponse;
import com.restfulbooker.services.BookingService;
import com.restfulbooker.testdata.BookingDataFactory;

@Test
public class GetBookingTest {
	
	public void getBookingByID() {

	    BookingService bookingService = new BookingService();

	    // Create Booking
	    BookingRequest bookingRequest = BookingDataFactory.createBooking();

	    BookingResponse bookingResponse =
	            bookingService.createBooking(bookingRequest);

	    // Get Booking
	    BookingRequest actual =
	            bookingService.getBookingById(
	                    bookingResponse.getBookingid());

	    Assert.assertNotNull(actual);

	    BookingAssertion.verifyBooking(bookingRequest,actual);
		
	}
}
