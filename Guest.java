//add input validation! should 

package hotel;

public class Guest extends Person{
	
	//fields
	private String reservationNumber;
	private String phoneNumber;
	private String email;
	
	//constructors
	public Guest(String firstName, String lastName, Gender gender, Address address, String birthdate, String reservationNumber, String phoneNumber, String email) {
		super(firstName, lastName, gender, address, birthdate);
		this.reservationNumber = reservationNumber;
		this.phoneNumber = phoneNumber;
		this.email = email;
	}
	
	public Guest(Person person, String reservationNumber, String phoneNumber, String email) {
		super(person.getFirstName(), person.getLastName(), person.getGender(), person.getAddress(), person.getBirthdate());
		this.reservationNumber = reservationNumber;
		this.phoneNumber = phoneNumber;
		this.email = email;
	}
	
	public Guest(Guest g) {
		this(g.getFirstName(), g.getLastName(), g.getGender(), g.getAddress(), g.getBirthdate().toString(), g.reservationNumber, g.phoneNumber, g.email);
	}
	
	//setters
	public void setReservationNumber(String reservationNumber) {
		this.reservationNumber = reservationNumber;
	}
	
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}

	//getters
	public String getReservationNumber() {
		return reservationNumber;
	}
	
	public String getPhoneNumber() {
		return phoneNumber;
	}
	
	public String getEmail() {
		return email;
	}

	//toString() method
	@Override
	public String toString() {
		
		StringBuilder sb = new StringBuilder();
		
		sb.append(super.toString());
		sb.append(" Their reservation number is " + reservationNumber);
		sb.append(", their phone number is " + phoneNumber);
		sb.append(" and their email is " + email + ".");
		
		return sb.toString();
	}
	
	//equals() method
	@Override
	public boolean equals(Object obj) {
		
		if (this == obj)
			return true;
		
		if (obj == null)
			return false;
		
		if (this.getClass() != obj.getClass())
			return false;
		
		Guest other = (Guest) obj;
		
		if (this.reservationNumber == null) {
			if (other.reservationNumber == null)
				return false;
		}
		
		else if (!(this.reservationNumber.equals(other.reservationNumber)))
				return false;
		
		return true;
	}
}
