package hotel;

import java.time.*;

public class Person {

	//fields
	private String firstName;
	private String lastName;
	private Gender gender;
	private Address address;
	private LocalDate birthdate;
	
	//constructors
	public Person(String firstName, String lastName, Gender gender, Address address, String birthdate) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.gender = gender;
		this.address = address;
		this.birthdate = LocalDate.parse(birthdate);
	}
	
	public Person(String firstName, String lastName, Gender gender, String street, String city, String state, String zip, String birthdate) {
		this(firstName, lastName, gender, new Address(street, city, state, zip), birthdate);
	}
	
	public Person(String firstName, String lastName, Gender gender, Address address, LocalDate birthdate) {
		this(firstName, lastName, gender, address, birthdate.toString()); 
	}
	
	public Person(Person p) {
		this(p.firstName, p.lastName, p.gender, p.address, p.birthdate);
	}
	
	//getters
	
	public String getFirstName() {
		return firstName;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public Gender getGender() {
		return gender;
	}
	
	public LocalDate getBirthdate() {
		return birthdate;
	}
	
	public Address getAddress() {
		return address;
	}
	
	//setters
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	public void setAddress(Address address) {
		this.address = address;
	}

	//toString() method
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		
		sb.append(firstName + " ");
		sb.append(lastName + " is of the ");
		sb.append(gender + " gender and lives at ");
		sb.append(address + " and was born ");
		sb.append(birthdate + ".");
		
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
		
		Person other = (Person) obj;
		
		if (other.lastName == null)
			return false;
		
		else if (!(this.lastName.equals(other.lastName)))
			return false;
		
		if (other.firstName == null)
			return false;
		
		else if(!(this.firstName.equals(other.firstName)))
			return false;
		
		if (this.birthdate != other.birthdate)
			return false;
		
		return true;
	}
}
