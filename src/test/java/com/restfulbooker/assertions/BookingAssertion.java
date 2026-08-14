package com.restfulbooker.assertions;

import org.testng.Assert;

import com.restfulbooker.pojo.BookingRequest;

public class BookingAssertion {
	private BookingAssertion() {

	}

	public static void verifyBooking(BookingRequest actual, BookingRequest expected) {
		Assert.assertEquals(actual.getFirstname(), expected.getFirstname(), "First Name mismatch");
		Assert.assertEquals(actual.getLastname(), expected.getLastname(), "Last Name mismatch");
		Assert.assertEquals(actual.getTotalprice(), expected.getTotalprice(), "Total price mismatch");
		Assert.assertEquals(actual.getAdditionalneeds(), expected.getAdditionalneeds(), "Additional Needs mismatch");
		Assert.assertEquals(actual.isDepositpaid(), expected.isDepositpaid(), "Deposit Paid mismatch");
		Assert.assertNotNull(actual.getBookingdates(), "Booking Dates should not be null");
		Assert.assertEquals(actual.getBookingdates().getCheckin(), expected.getBookingdates().getCheckin(),
				"Checkin Date mismatch");
		Assert.assertEquals(actual.getBookingdates().getCheckout(), expected.getBookingdates().getCheckout(),
				"Checkout Date mismatch");

	}
}
