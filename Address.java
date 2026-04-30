package hotel;

public class Address {
	
	//fields
	private String street;
	private String city;
	private String state;
	private String zip;
	
	//constructors
	public Address(String street, String city, String state, String zip) {
		this.street = street;
		this.city = city;
		this.state = state;
		this.zip = zip;
	}

	public Address(Address other) {
		this(other.street, other.city, other.state, other.zip);
	}
	
	//getters
	public String getStreet() {
		return street;
	}
	
	public String getCity() {
		return city;
	}
	
	public String getState() {
		return state;
	}
	
	public String getZip() {
		return zip;
	}
	
	//toString() method
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		
		sb.append(street);
		sb.append(" " + city);
		sb.append(" " + state);
		sb.append(" " + zip);
		
		return sb.toString();
	}
}
