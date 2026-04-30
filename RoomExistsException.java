package hotel;

public class RoomExistsException extends RuntimeException{
	public RoomExistsException () {
		   super ("This room exists. Try again.");
	   }
	   
	   public RoomExistsException(String message) {
		   super(message);
	   }
}
