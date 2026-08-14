package com.restfulbooker.tests;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.restfulbooker.assertions.BookingAssertion;
import com.restfulbooker.pojo.BookingRequest;
import com.restfulbooker.pojo.BookingResponse;
import com.restfulbooker.services.BookingService;
import com.restfulbooker.testdata.BookingDataFactory;
import com.restfulbooker.utils.Log;
import com.restfulbooker.utils.TokenManager;

import io.restassured.response.Response;

public class End2EndTest {

	private final BookingService bookingService = new BookingService();

	private BookingRequest bookingRequest;
	private BookingResponse bookingResponse;
	private String token;

	@Test(priority = 1)
	public void createBooking() {

		token = TokenManager.getToken();

		bookingRequest = BookingDataFactory.createBooking();

		bookingResponse = bookingService.createBooking(bookingRequest);

		Assert.assertNotNull(bookingResponse);
		Assert.assertTrue(bookingResponse.getBookingid() > 0);

		BookingAssertion.verifyBooking(bookingRequest, bookingResponse.getBooking());

		Log.logger.info("Create Booking Passed");
	}

	@Test(dependsOnMethods = "createBooking")
	public void getBooking() {

		BookingRequest response = bookingService.getBookingById(bookingResponse.getBookingid());

		BookingAssertion.verifyBooking(bookingRequest, response);

		Log.logger.info("Get Booking Passed");
	}

	@Test(dependsOnMethods = "getBooking")
	public void updateBooking() {

		bookingRequest.setFirstname("Disha");
		bookingRequest.setLastname("Jaiswal");
		bookingRequest.setAdditionalneeds("Lunch");
		bookingRequest.setTotalprice(112);

		BookingRequest response = bookingService.updateBooking(bookingResponse.getBookingid(), bookingRequest, token);

		BookingAssertion.verifyBooking(bookingRequest, response);

		Log.logger.info("Update Booking Passed");
	}

	@Test(dependsOnMethods = "updateBooking")
	public void partialUpdateBooking() {

		BookingRequest patch = new BookingRequest();
		patch.setFirstname("Jim");

		BookingRequest response = bookingService.partialUpdateBooking(bookingResponse.getBookingid(), patch, token);

		Assert.assertEquals(response.getFirstname(), "Jim");

		Log.logger.info("Partial Update Passed");
	}

	@Test(dependsOnMethods = "partialUpdateBooking")
	public void deleteBooking() {

		Response response = bookingService.deleteBooking(bookingResponse.getBookingid(), token);

		Assert.assertEquals(response.statusCode(), 201);

		Log.logger.info("Delete Booking Passed");
	}
}