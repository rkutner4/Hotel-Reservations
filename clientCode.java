package hotel;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;

public class clientCode {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Hotel hotel = new Hotel();

		displayHotel(hotel);
		
		int choice = 0;
		
		while (choice != 7) {
			displayMenu();
			choice = input.nextInt();
			while (choice < 1 && choice > 7) {
				System.out.println("Invalid choice. Try again. ");
				choice = input.nextInt();
			}
			switch(choice) {
				case 1:
					makeRooms(hotel);
					displayHotel(hotel);
					break;
				case 2:
					makeReservations(hotel, hotel.getRooms());
					displayHotel(hotel);
					break;
				case 3:
					makeEmployees(hotel, hotel.getEmployees());
					displayHotel(hotel);
					break;
				case 4:
					cancelHotelReservation(hotel);
					displayHotel(hotel);
					break;
					
				case 5:
					specificRoom(hotel);
					break;
					
				case 6:
					specificGuest(hotel);
					break;
				case 7:
					System.out.println("Exiting program.\n");
					displayHotel(hotel);
					break;
			}
		}
		//add more rooms
		
		//add reservations
		
		//add employees
		
		//menu to display
		//book
		//cancel
		//roomdeets
		//guestdeets
	}
	
	public static Hotel makeRooms(Hotel hotel) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Now we will be adding rooms. Answer the following questions to add a room.");
		
		char i = 'a';
		
		boolean validRoom = false;
		boolean validRoomNumber;
		
		while (i == 'a') {
			while(!validRoom)  {
				try {
					
					validRoomNumber = false;
					int roomNumber = -1;

					while (!validRoomNumber) {
						try {
							System.out.println("What is the room number?");
							roomNumber = input.nextInt();
							input.nextLine();
							
							while (roomNumber < 0) {
								System.out.println("Only positive room number values. Try again.");
								roomNumber = input.nextInt();
								input.nextLine();
							}
							
							validRoomNumber = true;
						} catch (InputMismatchException e) {
					        System.out.println("Invalid input. Numeric values only. ");
					        input.nextLine();
					    }
					}
					
					System.out.println("What type is the room?");
					String roomType = input.nextLine();
					
					boolean isAvailable = true;
					
					try {
						System.out.println("Is the room available? 1 for yes 2 for no");

						int tempAvail = input.nextInt();
						
						while (tempAvail != 1 && tempAvail != 2) {
							System.out.println("Invalid input. Is the room available? 1 for yes 2 for no");
							tempAvail = input.nextInt();
							
							if (tempAvail == 1) {
								isAvailable = true;
							}
							
							else {
								isAvailable = false;
							}
						}
					} catch (InputMismatchException e) {
				        System.out.println("Invalid input. Try again.");
				        input.nextLine();
				    }

					input.nextLine();
							
					double nightlyRate = -1; 
					boolean validRate = false;

					while (!validRate) {
					    try {
					        System.out.println("How much does the room cost? ");
					        nightlyRate = input.nextDouble();
					        input.nextLine();
					        if (nightlyRate < 0) {
					            throw new InvalidRateException(); 
					        }
					        validRate = true;
					    } catch (InvalidRateException e) {
					        System.out.println(e.getMessage());
					        input.nextLine();
					    } catch (InputMismatchException e) {
					        System.out.println("Invalid input. Please enter a numeric value.");
					        input.nextLine();
					    }
					}
					
					Room room = new Room(roomNumber, roomType, isAvailable, nightlyRate);
					
					if (hotel.getRooms().contains(room)) {
						throw new RoomExistsException();
					}
					
					hotel.addRoom(room);
					
					validRoom = true;

			} catch(RoomExistsException e) {
				System.out.println(e.getMessage());
		        input.nextLine();
				}
			}
			
			
			System.out.println("Room successfully added! Press 'a' to add another room or anything else to exit.");
		    String tempInput = input.nextLine();
		    while (tempInput.isEmpty()) {
		        System.out.println("No input provided. Please press 'a' to add another employee or any other character to exit.");
		        tempInput = input.nextLine();
		    }

		    i = tempInput.charAt(0);
		    
		    validRoom = false;
		    validRoomNumber = false;
		    
		}

		return hotel;
	}
	
	//add reservation exist exception
	public static Hotel makeReservations(Hotel hotel, ArrayList <Room> rooms) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Now we will be adding reservations. Answer the following questions to add a reservation.");
		
		char i = 'a';
		
		while (i == 'a') {
	
			System.out.println("Which room would you like to book? Enter the the number from the menu not the actual room number. ");
			
			hotel.displayRooms(rooms);
			
			int room = input.nextInt();
			
			while (room < 1 || room > rooms.size()) {
				System.out.println("Invalid room entry. Remember to only enter the the number from the menu not the actual room number.");
				room = input.nextInt();

			}
			
			input.nextLine();
			
			System.out.println("Now we will add you as a guest.");
			Guest guest = new Guest(makeGuest());
			
			//add check-in date
			LocalDate checkInDate = null;
			String tempCheckInDate;
			System.out.println("When would you like to check-in? (YYYY-MM-DD)");
			boolean validCheckInDate = false;
			while (!validCheckInDate) {
				try {
					tempCheckInDate = input.nextLine();
					checkInDate = LocalDate.parse(tempCheckInDate);
					if (checkInDate.isAfter(LocalDate.now())) {
						validCheckInDate = true;
				       } else {
				           System.out.println("Check-in date must be in the future. Please try again.");
				       }
				} catch (DateTimeParseException e) {
			        System.out.println("Invalid date format. Please enter the date as YYYY-MM-DD.");
				}
			}
	
			//add check out date
			LocalDate checkOutDate = null;
			String tempCheckOutDate;
			System.out.println("When would you like to check-out? (YYYY-MM-DD)");
			boolean validCheckOutDate = false;
			while (!validCheckOutDate) {
				try {
					tempCheckOutDate = input.nextLine();
					checkOutDate = LocalDate.parse(tempCheckOutDate);
					if (checkOutDate.isAfter(checkInDate)) {
						validCheckOutDate = true;
				       } else {
				           System.out.println("Check-out date must be after check-in date. Please try again.");
				       }
				} catch (DateTimeParseException e) {
			        System.out.println("Invalid date format. Please enter the date as YYYY-MM-DD.");
				}
			}
			
			//confirm reservation
			BookingStatus bookingStatus = null;
			
			boolean check = rooms.get(room-1).getIsAvailable();
			
			if (check == true) {
				bookingStatus = BookingStatus.CONFIRMED;
				rooms.get(room-1).setIsAvailable(false);
			}
			
			Reservation reservation = new Reservation(rooms.get(room-1), guest, bookingStatus, checkInDate, checkOutDate);
			hotel.addReservation(reservation);
			
			System.out.println("Reservation successfully added! Press 'a' to add another reservation or anything else to exit.");
		    String tempInput = input.nextLine();
			while (tempInput.isEmpty()) {
				System.out.println("No input provided. Please press 'a' to add another reservation or any other character to not.");
				tempInput = input.nextLine();
			}
		    
			i = tempInput.charAt(0);
			}

		return hotel;
	}
	
	//method to display the hotel
	public static void displayHotel(Hotel hotel) {
		System.out.println(hotel.toString());
	}

	//method to display the menu
	public static void displayMenu() {
		System.out.println("\n\nPick from the following options to interact with the hotel.\n1) Add rooms\n2) Add reservations\n3) Add employees\n4) Cancel a reservation\n5)Find information about a specific room\n6)Find information about a specific guest\n7)Exit the program.");
	}
	
	
	//method to make a person
	public static Person makePerson() {
		
		Scanner input = new Scanner(System.in);
		
		//add first name
		System.out.println("What is your first name?");
		String firstName = input.nextLine();
		
		//add last name
		System.out.println("What is your last name?"); 
		String lastName = input.nextLine();
		
		//add gender
		Gender gender = Gender.M;
		boolean check = false;
		while (!check) {
			try {
				System.out.println("What gender are you? 1 for male, 2 for female."); 
				int tempGender = input.nextInt();
				
				while (tempGender != 1 && tempGender != 2) {
					System.out.println("Inavlid input. Try again. 1 for male, 2 for female.");
					tempGender = input.nextInt();
				}
				
				if (tempGender == 1) {
					gender = Gender.M;
				}
				
				if (tempGender == 2) {
					gender = Gender.F;
				}
				
				check = true;
			
			} catch (InputMismatchException e) {
		        System.out.println("Invalid input. Try again.");
		        input.nextLine();
		        check = false;
		    }
		}
		
		//add address
		Address address = makeAddress();
		
		//add birthdate
		LocalDate tempDate;
		String birthdate = "";
		input.nextLine();
		System.out.println("What is your birthdate? (YYYY-MM-DD) ");
		boolean validDate = false;
		while (!validDate) {
		    try {
		        birthdate = input.nextLine();
		        tempDate = LocalDate.parse(birthdate);
		        if (tempDate.isBefore(LocalDate.now())) {
		            validDate = true;
		        } else {
		            System.out.println("Birthdate must be in the past. Please try again.");
		        }
		    } catch (DateTimeParseException e) {
		        System.out.println("Invalid date format. Please enter the date as YYYY-MM-DD.");
		    }
		}
		
		Person person = new Person(firstName, lastName, gender, address, birthdate);
		
		return person;
	}
	
	//method to make a guest
	public static Guest makeGuest() {
		Scanner input = new Scanner(System.in);
		
		Person person = makePerson();
		
		System.out.println("What is your reservation number?");
		String reservationNumber = input.nextLine();
		
		//add phone number
		String phoneNumber = "";
		boolean validPhoneNumber = false;
		System.out.println("What is your phone number? Only numbers please.");
		while (!validPhoneNumber) {
		    phoneNumber = input.nextLine();
		    if (phoneNumber.matches("\\d+")) { 
		        validPhoneNumber = true;
		    } else {
		        System.out.println("Invalid phone number format. Only enter numbers please.");
		    }
		}
		
		//add email
		String email = "";
		boolean validEmail = false;

		while (!validEmail) {
		    System.out.println("What is your email address?");
		    email = input.nextLine();

		    if (email.contains("@") && email.contains(".")) {
		        validEmail = true;
		    } else {
		        System.out.println("Invalid email format. Please try again.");
		    }
		}
		
		Guest guest = new Guest(person, reservationNumber, phoneNumber, email);
		return guest;
	}
	
	//method to add an address
	public static Address makeAddress() {
		Scanner input = new Scanner(System.in);
		
		System.out.println("\nAnswer the following questions to complete your address.\nStreet: ");
		String street = input.nextLine();
		
		System.out.println("\nCity: ");
		String city = input.nextLine();
		
		System.out.println("\nState: ");
		String state = input.nextLine();
		
		System.out.println("\nZipcode: ");
		String zip = input.nextLine();
		
		Address address = new Address(street, city, state, zip);
		
		return address;
	}
	
	//method to add employees
	public static Hotel makeEmployees(Hotel hotel, ArrayList <Employee> employees) throws EmployeeExistsException{
		System.out.println("Now we will be adding employees. Answer the following questions to add a employees.");
		Scanner input = new Scanner(System.in);

		char i = 'a';
				
		while (i == 'a') {
		
			try {
			
				Person person = makePerson();
				
				// String employeeID, String role, String department
				
				System.out.println("What is your employee ID?");
				String employeeID = input.nextLine();
				
				System.out.println("What is your role?");
				String role = input.nextLine();
				
				System.out.println("What is your department?");
				String department = input.nextLine();
				
				Employee employee = new Employee(person, employeeID, role, department);
				
				if (employees.contains(employee)) {
					throw new EmployeeExistsException();
				}
				
				hotel.addEmployee(employee);
				
				System.out.println("Employee successfully added! Press 'a' to add another employee or anything else to exit.");
			    String tempInput = input.nextLine();
				while (tempInput.isEmpty()) {
					System.out.println("No input provided. Please press 'a' to add another employee or any other character to not.");
					tempInput = input.nextLine();
				}
			    
				i = tempInput.charAt(0);
				} catch (EmployeeExistsException e) {
				System.out.println("This employee exists already. Please try again.");
			} 
		
		}
		
		return hotel;
	}
	
	//method to cancel a reservation
	public static Hotel cancelHotelReservation(Hotel hotel) throws ReservationNotFoundException{
		
		Scanner input = new Scanner(System.in);
		
		char i = 'a';
		
		while (i == 'a') {
		
			try {
			
				System.out.println("Now we will cancel your reservation. What is your reservation number?");
				String reservationNumber = input.nextLine();
				
				if (!(hotel.hasReservation(reservationNumber))) {
					throw new ReservationNotFoundException();
				}
				
				hotel.cancelReservation(reservationNumber);
				
				System.out.println("Reservation successfully cancled! Press 'a' to cancel another reservation or anything else to exit.");
			    String tempInput = input.nextLine();
				while (tempInput.isEmpty()) {
					System.out.println("No input provided. Please press 'a' to cancel another reservation or any other character to not.");
					tempInput = input.nextLine();
				}
			    
				i = tempInput.charAt(0);		
			} catch (ReservationNotFoundException e) {
				System.out.println("This reservation does not exists. Please try again.");
			} 
		
		}

		
		return hotel;
	}
	
	//method to find info about a specific room
	public static void specificRoom(Hotel hotel) throws RoomNotFoundException{
		Scanner input = new Scanner(System.in);
		
		char i = 'a';
		
		while (i == 'a') {
		
			try {
			
				System.out.println("Which room number would you like to find information on?");
				int roomNumber = input.nextInt();
				
				if (!(hotel.hasRoom(roomNumber))) {
					throw new RoomNotFoundException();
				}
				
				System.out.println(hotel.findRoom(roomNumber));
				input.nextLine();
				
				System.out.println("Press 'a' to find another room or anything else to exit.");
			    String tempInput = input.nextLine();
				while (tempInput.isEmpty()) {
					System.out.println("No input provided. Please press 'a' to find another room or any other character to not.");
					tempInput = input.nextLine();
				}
			    
				i = tempInput.charAt(0);
			} catch (RoomNotFoundException e) {
				System.out.println("This room does not exists. Please try again.");
			} 
		
		}
	}
	
	//method to find info about a specific guest
	public static void specificGuest(Hotel hotel) throws GuestNotFoundException{
		Scanner input = new Scanner(System.in);
		
		char i = 'a';
		
		while (i == 'a') {
		
			try {
			
				System.out.println("Which guest would you like to find information on? Enter their reservation number.");
				String reservationNumber = input.nextLine();
				
				if (!(hotel.hasGuest(reservationNumber))) {
					throw new GuestNotFoundException();
				}
				
				System.out.println(hotel.findGuest(reservationNumber));
				input.nextLine();
				
				System.out.println("Press 'a' to find another guest or anything else to exit.");
			    String tempInput = input.nextLine();
				while (tempInput.isEmpty()) {
					System.out.println("No input provided. Please press 'a' to find another guest or any other character to not.");
					tempInput = input.nextLine();
				}
			    
				i = tempInput.charAt(0);
			} catch (GuestNotFoundException e) {
				System.out.println("This guest does not exists. Please try again.");
			} 
		
		}
	}
	
}