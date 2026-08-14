package com.restfulbooker.services;

import com.restfulbooker.base.BaseApiClient;
import com.restfulbooker.endpoints.ApiEndPoints;
import com.restfulbooker.pojo.BookingRequest;
import com.restfulbooker.pojo.BookingResponse;
import com.restfulbooker.utils.Log;

import io.restassured.response.Response;

public class BookingService extends BaseApiClient {

	public BookingResponse createBooking(BookingRequest bookingReq) {
		Log.logger.info("Sending POST Request : " + ApiEndPoints.BOOKING);
		BookingResponse response = post(ApiEndPoints.BOOKING, bookingReq, BookingResponse.class);
		Log.logger.info("Booking Created ");
		return response;
	}

	public Response createBookingResponse(BookingRequest bookingRequest) {
		return postResponse(ApiEndPoints.BOOKING, bookingRequest);
	}

	public BookingRequest getBookingById(int id) {
		Log.logger.info("Sending GET Request : " + id);
		BookingRequest response = get(ApiEndPoints.BOOKING_BY_ID, id, BookingRequest.class);
		Log.logger.info("GET Request Successful");
		return response;
	}

	public Response getBookingResponse(int id) {
		return getResponse(ApiEndPoints.BOOKING_BY_ID, id);
	}
	
	public BookingRequest updateBooking(int id, BookingRequest bookingRequest, String token) {
		Log.logger.info("Sending PUT Request : " + id);
		BookingRequest response = put(ApiEndPoints.BOOKING_BY_ID, id, bookingRequest, token, BookingRequest.class);
		Log.logger.info("Booking Updated Successfully");
		return response;

	}
	
	public Response updateBookingResponse(int id,BookingRequest bookingRequest, String token) {
		return putResponse(ApiEndPoints.BOOKING_BY_ID, id, bookingRequest, token);
	}
	

	public BookingRequest partialUpdateBooking(int id, BookingRequest bookingRequest, String token) {
		Log.logger.info("Sending PATCH Request : " + id);
		BookingRequest response = patch(ApiEndPoints.BOOKING_BY_ID, id, bookingRequest, token, BookingRequest.class);
		Log.logger.info("Booking Partially Updated");
		return response;
	}
	
	public Response partialUpdateBookingResponse(int id,BookingRequest bookingRequest, String token) {
		return patchResponse(ApiEndPoints.BOOKING_BY_ID, id, bookingRequest, token);
	}
	

	public Response deleteBooking(int id, String token) {
		Log.logger.info("Sending DELETE Request : " + id);
		Response response = delete(ApiEndPoints.BOOKING_BY_ID, id, token);
		Log.logger.info("Booking Deleted Successfully");
		return response;
	}

}
