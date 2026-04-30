package hotel;

public class ReservationNotFoundException extends RuntimeException {
	public ReservationNotFoundException () {
		   super ("Reservation not found. Try again.");
	   }
	   
	   public ReservationNotFoundException(String message) {
		   super(message);
	   }
}
