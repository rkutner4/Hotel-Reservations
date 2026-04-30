package hotel;

public class GuestNotFoundException extends RuntimeException{
	public GuestNotFoundException () {
		   super ("Guest not found. Try again.");
	   }
	   
	   public GuestNotFoundException(String message) {
		   super(message);
	   }
}
