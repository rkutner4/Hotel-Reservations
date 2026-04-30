package hotel;

public class InvalidRateException extends RuntimeException{
  
	public InvalidRateException () {
	   super ("Invalid rate. Try again.");
   }
   
   public InvalidRateException(String message) {
	   super(message);
   }
}
