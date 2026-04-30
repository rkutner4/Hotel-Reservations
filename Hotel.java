package hotel;

import java.util.*;

public class Hotel {

	//fields
	private ArrayList <Room> rooms;
	private ArrayList <Reservation> reservations;
	private ArrayList <Employee> employees;
	
	//constructors
	public Hotel() {
		rooms = new ArrayList<>();
		reservations = new ArrayList<>();
		employees = new ArrayList<>();
	}
	
	public Hotel(ArrayList <Room> rooms, ArrayList <Reservation> reservations, ArrayList <Employee> employees) {
		this.rooms =  new ArrayList<>(rooms);
		this.reservations =  new ArrayList<>(reservations);
		this.employees =  new ArrayList<>(employees);
	}
	

	//setters
	public void setRooms(ArrayList <Room> rooms) {
		this.rooms =  new ArrayList<>(rooms);
	}
	
	public void setReservations(ArrayList <Reservation> reservations) {
		this.reservations =  new ArrayList<>(reservations);
	}
	
	public void setEmployees(ArrayList<Employee> employees) {
		this.employees = new ArrayList<>(employees);
	}
	
	//getters
	public  ArrayList<Room> getRooms(){
		return new ArrayList<>(rooms);
	}
	
	public ArrayList<Reservation> getReservations() {
		return new ArrayList<>(reservations);
	}
	
	public ArrayList<Employee> getEmployees() {
		return new ArrayList<>(employees);
	}
	
	//toString() method
	@Override
	public String toString() {
		
		StringBuilder sb = new StringBuilder();
		
		sb.append("This is the status of our hotel so far:\n\nThe rooms are: ");
		
		for (int i = 0; i < rooms.size(); i++) {
			sb.append(rooms.get(i).toString());
			if (i < (rooms.size() - 1)) {
				sb.append(", ");
			}
		}
		
		sb.append("\nThe reservations are: ");
		
		for (int i= 0; i < reservations.size(); i++) {
			sb.append(reservations.get(i).toString());
			if (i < (reservations.size()-1)) {
				sb.append(", ");
			}
		}
		
		sb.append("\nThe employees are: ");
		
		for (int i = 0; i < employees.size(); i++) {
			sb.append(employees.get(i).toString());
			if (i < (employees.size()-1)) {
				sb.append(", ");
			}
		}
		
		return sb.toString();
	}
	
	//method to add a room do I put the exception in the header
	public void addRoom(Room r) throws RoomExistsException {
		
		if (rooms.contains(r)) {
			//make sure to also handle in client code
			throw new RoomExistsException();
		}
		
		rooms.add(r);
	}
	
	//method to add a reservation: make sure you can do .conatains even though reservation doesn't have an equals method **make it
	public void addReservation(Reservation reservation) throws ReservationExistsException {
		if (reservations.contains(reservation)) {
			//make sure to also handle in client code
			throw new ReservationExistsException();
		}
		reservations.add(reservation);
	}
	
	//method to cancel a reservation
	public void cancelReservation(String reservationNumber) throws ReservationNotFoundException {
		
		boolean found = false;
		
		Reservation r = null;
		
		for (Reservation reservation: reservations) {
			if (reservation.getGuest().getReservationNumber().equals(reservationNumber)) {
				r = reservation;
				makeRoomAvailable(rooms, reservation);
				found = true;
			}
		}
		
		if (found) {
			reservations.remove(r);
		}
		
		if (!found) {
			throw new ReservationNotFoundException();
		}
	}
	
	//method to make a room available
	public ArrayList <Room> makeRoomAvailable(ArrayList <Room> rooms, Reservation reservation) {
		int r = reservation.getRoom().getRoomNumber();
		for (Room room: rooms) {
			if (r == room.getRoomNumber()) {
				room.setIsAvailable(true);
			}
		}
		return rooms;
	}
	
	//method to find a information about a room 
	public String findRoom(int roomNumber) {
		for (Room room : rooms) {
		    if (room.getRoomNumber() == roomNumber) {
		    	return rooms.toString();
		    }
		}
	    throw new RoomNotFoundException("Room number " + roomNumber + " does not exist.");
	}
	
	// a method to return information about a guest
	public String findGuest(String reservationNumber) {
		
		for (Reservation r: reservations) {
			if (r.getGuest().getReservationNumber().equals(reservationNumber)) {
				return r.getGuest().toString();
			}
		}
		
		return null;
	}
	
	//a method to add an employee to the hotel
	public void addEmployee(Employee employee) throws EmployeeExistsException {
		Employee newEmployee = new Employee(employee);
		
		if (employees.contains(newEmployee)) {
			throw new EmployeeExistsException();
		}
		
		employees.add(newEmployee);
	}
	
	//method to find a information about a employee 
	public String findEmployee(String employeeID) {
		for (Employee  employee: employees) {
		    if (employee.getEmployeeID() == employeeID) {
		    	return employee.getEmployeeID().toString();
		    }
		}
		return null;		
	} 
	
	//method to display the rooms
	public void displayRooms(ArrayList <Room> rooms) {
		System.out.println("These are the rooms:");
		
		for(int i = 0; i < rooms.size(); i++) {
			
			System.out.println("\n" + (i+1) + ") " + rooms.get(i).toString());
			
		}
	}
	
	//method to check if a reservation exists based on a reservation number
	public boolean hasReservation(String reservationNumber) {
	    for (Reservation reservation : reservations) {
	        if (reservation.getGuest().getReservationNumber().equals(reservationNumber)) {
	            return true;
	        }
	    }
	    return false;
	}
	
	//method to check if a room exists based on a room number
	public boolean hasRoom(int roomNumber) {
	    for (Room room : rooms) {
	        if (room.getRoomNumber() == roomNumber) {
	            return true;
	        }
	    }
	    return false;
	}

	//method to check if a guest exists based on a reservation number
	public boolean hasGuest(String reservationNumber) {
	    for (Reservation reservation : reservations) {
	        if (reservation.getGuest().getReservationNumber().equals(reservationNumber)) {
	            return true;
	        }
	    }
	    return false;
	}
}
