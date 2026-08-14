package com.restfulbooker.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.restfulbooker.services.BookingService;
import com.restfulbooker.utils.TokenManager;

import io.restassured.response.Response;

public class DeleteBookingTest {
 @Test
 public void deleteBooking() {
	 String token = TokenManager.getToken();
	 BookingService bookingService = new BookingService();
	 Response res = bookingService.deleteBooking(3877,token);
	 Assert.assertEquals(201, res.getStatusCode());
	 Assert.assertEquals(res.getStatusLine(), "HTTP/1.1 201 Created");
 }
}
