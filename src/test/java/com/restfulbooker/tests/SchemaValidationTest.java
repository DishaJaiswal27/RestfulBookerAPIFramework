package com.restfulbooker.tests;

import org.testng.annotations.Test;

import com.restfulbooker.config.ConfigReader;
import com.restfulbooker.pojo.AuthRequest;
import com.restfulbooker.pojo.BookingRequest;
import com.restfulbooker.pojo.BookingResponse;
import com.restfulbooker.services.AuthService;
import com.restfulbooker.services.BookingService;
import com.restfulbooker.testdata.BookingDataFactory;
import com.restfulbooker.utils.Log;
import com.restfulbooker.utils.SchemaValidator;
import com.restfulbooker.utils.TokenManager;

import io.restassured.response.Response;

public class SchemaValidationTest {
	
	@Test
	public void validateAuthSchema() {
		Log.logger.info("Auth Schema Test Started");
		AuthRequest request = new AuthRequest();
		request.setUsername(ConfigReader.getProperty("username"));
		request.setPassword(ConfigReader.getProperty("password"));
		AuthService service = new AuthService();
		Response response = service.createTokenResponse(request);
		SchemaValidator.validate(response, "authSchema.json");
		Log.logger.info("Auth Schema Test Completed");
	}
	
	@Test
	public void validateCreateBookingSchema() {
		Log.logger.info("Create booking Schema Test Started");
		BookingRequest bookingRequest = BookingDataFactory.createBooking();
		BookingService bookingService = new BookingService();
		Response bookingResponse = bookingService.createBookingResponse(bookingRequest);
		SchemaValidator.validate(bookingResponse, "createBookingSchema.json");
		Log.logger.info("Create booking Schema Test Completed");
	}
	
	@Test
	public void validateGetBookingSchema() {
		Log.logger.info("Get booking Schema Test Started");
		BookingRequest bookingRequest = BookingDataFactory.createBooking();
		BookingService bookingService = new BookingService();
		BookingResponse bookingResponse = bookingService.createBooking(bookingRequest);
		Response getResponse = bookingService.getBookingResponse(bookingResponse.getBookingid());
		SchemaValidator.validate(getResponse, "getBookingSchema.json");
		Log.logger.info("Get booking Schema Test Completed");
	}
	
	@Test
	public void validateUpdateBookingSchema() {
		Log.logger.info("Update booking Schema Test Started");
		String token = TokenManager.getToken();
		BookingRequest bookingRequest = BookingDataFactory.createBooking();
		BookingService bookingService = new BookingService();
		BookingResponse bookingResponse = bookingService.createBooking(bookingRequest);
		bookingResponse.getBooking().setFirstname("Disha");
		bookingResponse.getBooking().setLastname("Jaiswal");
		bookingResponse.getBooking().setTotalprice(112);
		bookingResponse.getBooking().setDepositpaid(false);
		bookingResponse.getBooking().setAdditionalneeds("Brunch");
		
		Response getResponse = bookingService.updateBookingResponse(bookingResponse.getBookingid(), bookingResponse.getBooking(), token);
		SchemaValidator.validate(getResponse, "updateBookingSchema.json");
		Log.logger.info("Update booking Schema Test Completed");
	}
	
	@Test
	public void validatePartialUpdateBookingSchema() {
		Log.logger.info("Partial update booking Schema Test started");
		String token = TokenManager.getToken();
		BookingRequest bookingRequest = BookingDataFactory.createBooking();
		BookingService bookingService = new BookingService();
		BookingResponse bookingResponse = bookingService.createBooking(bookingRequest);
		bookingResponse.getBooking().setFirstname("Disha");
		Response getResponse = bookingService.partialUpdateBookingResponse(bookingResponse.getBookingid(), bookingResponse.getBooking(), token);
		SchemaValidator.validate(getResponse, "updateBookingSchema.json");
		Log.logger.info("Partial update Schema Test Completed");
	}
	
	

}
