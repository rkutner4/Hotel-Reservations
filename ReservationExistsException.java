package hotel;

public class ReservationExistsException extends RuntimeException {
	public ReservationExistsException() {
		   super ("This reservation exists. Try again.");
	   }
	   
	   public ReservationExistsException(String message) {
		   super(message);
	   }
}
