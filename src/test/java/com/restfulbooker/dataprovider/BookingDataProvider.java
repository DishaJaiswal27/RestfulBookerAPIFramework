package com.restfulbooker.dataprovider;

import org.testng.annotations.DataProvider;

public class BookingDataProvider {

	@DataProvider(name = "bookingData")
	public Object[][] bookingData() {
		return new Object[][] {

				{ "Jim", "Arora", 111, true, "Breakfast" },

				{ "Disha", "Sharma", 200, false, "Lunch" },

				{ "Rahul", "Verma", 350, true, "Dinner" }

		};
	}
}
