package com.exam;

import java.io.IOException;
import java.time.LocalDate;
import java.util.function.Predicate;

public class Main {
	public static void main(String[] args) {
		Garage g = new Garage();
		g.addBooking(1, "Lakhay", "MH03AB3802", "REGULAR", "2026-04-16");
		g.addBooking(2, "Aman", "MH03AB3832", "REPAIR", "2026-04-16");
		g.addBooking(3, "atul", "MH03AB3802", "REGULAR", "2026-05-16");

		Predicate<Booking> serviceDatePredicate = (b) -> {
			if (b.ServiceDate.compareTo(LocalDate.parse("2026-04-16")) == 0)
				return true;
			return false;
		};
		g.removeBooking(1);
		try {
			g.SaveAllBookings("D:\\java\\Question\\src\\com\\exam\\file.bat");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			g.LoadAllBookings("D:\\java\\Question\\src\\com\\exam\\file.bat");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
//		g.displayAllBooking(serviceDatePredicate);
//		g.displayBookingSummary();
	}

}
