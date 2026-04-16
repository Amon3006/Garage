package com.exam;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Booking implements Serializable {
	public enum Servicetype {REGULAR, REPAIR, CLEANING}

	int BookingId;
	String customername;
	String VichleNumber;
	Servicetype  serviceType; 
	LocalDate ServiceDate;

	Booking(int BookingId,String customername,String VichleNumber,String serviceType,String ServiceDate){
		this.BookingId=BookingId;
		this.customername=customername;
		this.VichleNumber=VichleNumber;
		///gfdhjgfljhgilujg
		this.ServiceDate=LocalDate.parse(ServiceDate);
		this.serviceType=Servicetype.valueOf(serviceType);
		
	}
	
	
	




public int getBookingId() {
		return BookingId;
	}







	public void setBookingId(int bookingId) {
		BookingId = bookingId;
	}







@Override
	public String toString() {
		return "Booking [BookingId=" + BookingId + ", customername=" + customername + ", VichleNumber=" + VichleNumber
				+ ", serviceType=" + serviceType + ", ServiceDate=" + ServiceDate + ", calculateserviceCost()="
				+ calculateserviceCost() + "]";
	}







abstract int calculateserviceCost();
}
