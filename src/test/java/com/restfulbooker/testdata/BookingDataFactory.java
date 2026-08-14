package com.restfulbooker.testdata;

import com.restfulbooker.pojo.BookingRequest;
import com.restfulbooker.utils.JsonUtil;

public class BookingDataFactory {

	public static BookingRequest createBooking() {
        return JsonUtil.readBookingData();
		
	}
}
