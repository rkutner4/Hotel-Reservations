//add input validation

package hotel;

public class Room {
	
	//fields
	private int roomNumber;
	private String roomType;
	private boolean isAvailable;
	private double nightlyRate;
		

	//constructors: maybe make more
	public Room (int roomNumber, String roomType, boolean isAvailable, double nightlyRate) throws InvalidRateException {
		this.roomNumber = roomNumber;
		this.roomType = roomType;
		this.isAvailable = isAvailable;
			
		if (nightlyRate > 0)
			this.nightlyRate = nightlyRate;
		else {
			throw new InvalidRateException();
		}
	}

	public Room (Room other) throws InvalidRateException {
		this(other.roomNumber, other.roomType, other.isAvailable, other.nightlyRate);
	}
	
	//setters
	public void setRoomNumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}
	
	public void setRoomType(String roomType) {
		this.roomType = roomType;
	}
	
	public void setIsAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	
	public void setNightlyRate(double nightlyRate) {
		this.nightlyRate = nightlyRate;
	}
	
	//getters
	public int getRoomNumber() {
		return roomNumber;
	}
	
	public String getRoomType() {
		return roomType;
	}
	
	public boolean getIsAvailable() {
		return isAvailable;
	}
	
	public double getNightlyRate() {
		return nightlyRate;
	}
	
	//toString() method
	@Override
	public String toString() {
		String availability;
		if (isAvailable) {
			availability = "The room is avialable.";
		}
		
		else {
			availability = "The room is not available.";
		}
		StringBuilder sb = new StringBuilder();
		
		sb.append("Room number: " + roomNumber);
		sb.append(" and it is a " + roomType + " type of room. ");
		sb.append(availability);
		sb.append(String.format(" It costs $%.2f per night.", nightlyRate));
		
		return sb.toString();
	}
	
	//equals() method
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		
		if (obj == null)
			return false;
		
		if(this.getClass() != obj.getClass())
			return false;
		
		Room other = (Room) obj;
		
		if (this.roomNumber != other.roomNumber)
			return false;
		
		return true;
	}
}

