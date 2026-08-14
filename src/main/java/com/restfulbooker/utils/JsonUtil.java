package com.restfulbooker.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.restfulbooker.pojo.BookingRequest;
import java.io.File;

public class JsonUtil {
	public static final ObjectMapper mapper = new ObjectMapper();
	public static BookingRequest readBookingData() {
		try {
			return mapper.readValue(new File("src\\main\\resources\\booking.json"),BookingRequest.class);
		}catch(Exception e) {
			throw new RuntimeException();
		}
	}
}
