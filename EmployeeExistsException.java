package hotel;

public class EmployeeExistsException extends RuntimeException {
	public EmployeeExistsException() {
		   super ("This employee exists. Try again.");
	   }
	   
	   public EmployeeExistsException(String message) {
		   super(message);
	   }

}
