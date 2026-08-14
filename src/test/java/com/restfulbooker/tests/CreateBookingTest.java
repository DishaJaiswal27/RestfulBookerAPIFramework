package com.restfulbooker.tests;

import org.testng.annotations.Test;

import com.restfulbooker.assertions.BookingAssertion;
import com.restfulbooker.dataprovider.BookingDataProvider;
import com.restfulbooker.pojo.BookingRequest;
import com.restfulbooker.pojo.BookingResponse;
import com.restfulbooker.services.BookingService;
import com.restfulbooker.testdata.BookingDataFactory;

public class CreateBookingTest {

	@Test(dataProvider = "bookingData", dataProviderClass = BookingDataProvider.class)
	public void createBooking(String firstName, String lastName, int price, boolean deposit, String needs) {
		BookingRequest bookingRequest = BookingDataFactory.createBooking();
		bookingRequest.setFirstname(firstName);
		bookingRequest.setLastname(lastName);
		bookingRequest.setTotalprice(price);
		bookingRequest.setDepositpaid(deposit);
		bookingRequest.setAdditionalneeds(needs);


		BookingService bookingService = new BookingService();

		BookingResponse bookingResponse = bookingService.createBooking(bookingRequest);
		
		BookingAssertion.verifyBooking(bookingRequest, bookingResponse.getBooking());
		
		

	}
}
