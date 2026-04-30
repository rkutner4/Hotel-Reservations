package hotel;

public class RoomNotFoundException extends RuntimeException {
	public RoomNotFoundException () {
		   super ("Room not found. Try again.");
	   }
	   
	   public RoomNotFoundException(String message) {
		   super(message);
	   }
}
