package com.exam;

public class InvalidBookingException extends RuntimeException{
	InvalidBookingException(String s){
		super(s);
	}
}
