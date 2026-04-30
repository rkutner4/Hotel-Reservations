//add input validation!

package hotel;

public class Employee extends Person{

	//fields
	private String employeeID;
	
	private String role;
	
	private String department;
	
	//constructors
	public Employee(String firstName, String lastName, Gender gender, Address address, String birthdate, String employeeID, String role, String department) {
		super(firstName, lastName, gender, address, birthdate);
		this.employeeID = employeeID;
		this.role = role;
		this.department = department;
	}
	
	public Employee(Person person,  String employeeID, String role, String department) {
		super(person.getFirstName(), person.getLastName(), person.getGender(), person.getAddress(), person.getBirthdate());
		this.employeeID = employeeID;
		this.role = role;
		this.department = department;
	}
	
	public Employee(Employee e) {
		
		this(e.getFirstName(), e.getLastName(), e.getGender(), e.getAddress(), e.getBirthdate().toString(), e.employeeID, e.role, e.department); 
	}
	
	//setters
	public void setEmployeeID(String employeeID) {
		this.employeeID = employeeID;
	}
	
	public void setRole(String role) {
		this.role = role;
	}
	
	public void setDepartment(String department) {
		this.department = department;
	}
	
	//getters
	public String getEmployeeID() {
		return employeeID;
	}
	public String getDepartment() {
		return department;
	}
	
	public String getRole() {
		return role;
	}

	//toString() method
	@Override
	public String toString() {
		
		StringBuilder sb = new StringBuilder();
		
		sb.append(super.toString());
		sb.append(" This employee's ID is " + employeeID);
		sb.append(", they work in " + department);
		sb.append(" as a " + role + ".");
		
		return sb.toString();
	}
	
	//equals method
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		
		if (obj == null)
			return false;
		
		if(this.getClass() != obj.getClass())
			return false;
		
		Employee other = (Employee) obj;
		
		if (this.employeeID == null) {
			if (other.employeeID != null)
				return false;
		}
		
		else if (!(this.employeeID.equals(other.employeeID)))
			return false;
		
		return true;
	}
	
	
}
