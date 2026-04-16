package com.exam;

import java.io.Serializable;

public interface BookingService extends Serializable{
public void addBooking(Booking b);
public void removeBooking(int id);
public void listBookings();

default void  displayBookingSummary() {	
	
}


	

}
