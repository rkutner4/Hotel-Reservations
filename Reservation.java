package hotel;

import java.time.*;

public class Reservation {
	
	//fields
	private Room room;
	
	private Guest guest;
	
	private BookingStatus bookingStatus;
	
	private LocalDate checkInDate;
	
	private LocalDate checkOutDate;
	
	
//Make sure to validate that the check-out date is after the check-in date. Create an InvalidDateException to handle this exception.

	
	//constructors
	public Reservation(Room room, Guest guest, BookingStatus bookingStatus, LocalDate checkInDate, LocalDate checkOutDate) {
		this.room = room; 
		this.guest = guest; 
		this.bookingStatus = bookingStatus;
		this.checkInDate = checkInDate;
		this.checkOutDate = checkOutDate;
	}
	
	
	//setters
	public void setRoom(Room room) {
		this.room = room; 
	}
	
	public void setGuest(Guest guest) {
		this.guest = guest; 
	}
	
	public void setBookingStatus(BookingStatus bookingStatus) {
		this.bookingStatus = bookingStatus;
	}
	
	public void setCheckInDate(LocalDate checkInDate) {
		this.checkInDate = checkInDate;
	}
	
	public void setCheckOutDate(LocalDate checkOutDate) {
		this.checkOutDate = checkOutDate;
	}
	
	//getters
	public Room getRoom() {
		return room;
	}
	
	public Guest getGuest() {
		return guest;
	}
	
	public BookingStatus getBookingStatus() {
		return bookingStatus;
	}
	
	public LocalDate getCheckInDate() {
		return checkInDate;
	}
	
	public LocalDate getCheckOutDate() {
		return checkOutDate;
	}
	
	//toString()method
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		
		sb.append(room.getRoomNumber() + " has been requested to be booked by ");
		sb.append(guest.getFirstName() + " " + guest.getLastName());
		sb.append(". Their booking status is " + bookingStatus);
		sb.append(". They want to check in on " + checkInDate);
		sb.append(" and check out on " + checkOutDate + ".");
		
		return sb.toString();
	}
	
}
