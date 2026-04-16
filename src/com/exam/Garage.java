package com.exam;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.function.Predicate;

import com.exam.Booking.Servicetype;

public class Garage implements BookingService {
	ArrayList<Booking> bookings;

	Garage() {
		bookings = new ArrayList<>();
		
	}

	@Override
	public void addBooking(Booking b) {
		// TODO Auto-generated method stub
		bookings.add(b);

	}

	public void addBooking(int BookingId, String customername, String VichleNumber, String ServiceType,
			String ServiceDate) throws InvalidBookingException{
		
		if(LocalDate.parse(ServiceDate).compareTo(LocalDate.parse("2025-06-01"))<0) {
			throw new InvalidBookingException("date is less than 2025-06-01");
		}
		
		
		
		Booking b1 = new Booking(BookingId, customername, VichleNumber, ServiceType, ServiceDate) {
			int calculateserviceCost() {
				if (serviceType == Servicetype.valueOf("REGULAR")) {
					return 1000;
				} else if (serviceType == Servicetype.valueOf("REPAIR")) {
					return 2000;
				} else
					return 3000;
			}
		};

		addBooking(b1);

	}

	@Override
	public void removeBooking(int id) {
		
		for (Booking b : bookings) {
			if (b.BookingId == id) {
				bookings.remove(b);
			return;}
		}
		
		throw new IDNotFoundException("kha hai id");

	}

	@Override
	public void listBookings() {
		// TODO Auto-generated method stub

	}

	@Override
	public void displayBookingSummary() {
		int repairCount=0;
		int regularCount=0;
		int cleaningCount= 0;
		
		for(Booking b:bookings) {
			if(b.serviceType==Servicetype.valueOf("REGULAR")) {
				regularCount++;
			
			}
			else if(b.serviceType==Servicetype.valueOf("CLEANING")){
				cleaningCount++;
			}
			else {
				repairCount++;
			}
			
			System.out.println(b);	
		}
		
		System.out.println("The total bookings of regular  "+regularCount);
		System.out.println("The total bookings of cleaning  "+cleaningCount);
		System.out.println("The total bookings of repair  "+repairCount);
		
	}
	
	
	public void displayAllBooking(Predicate<Booking> p) {
		for (Booking b : bookings) {
			if (p.test(b)) {
				System.out.println(b);}
		}
	}
	
	public void SaveAllBookings(String path) throws IOException {
		try {
			FileOutputStream file = new FileOutputStream(path);
			ObjectOutputStream objOut = new ObjectOutputStream(file);
			objOut.writeObject(bookings);
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}

	
	static 	public void LoadAllBookings(String path) throws IOException {
		try {
			FileInputStream file = new FileInputStream(path);
			try (ObjectInputStream objin = new ObjectInputStream(file)) {
				try {
					@SuppressWarnings("unchecked")
					ArrayList<Booking> readed = (ArrayList<Booking>) objin.readObject();
					for(Booking b : readed)
						System.out.println(b);
				} catch (ClassNotFoundException | IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	
	
	

}