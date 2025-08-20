package java3;

public class Employee {
	String firstName;
	String lastName;
	int employeeId;
	double salary;
	
	// Constructor method initializes salary to zero
	
	public Employee()
	{
		salary = 0;
	}
	
	// getters for firstName lastName employeeId and salary
	
	public String getFirstName()
	{
		return firstName;
	}
	public String getLastName()
	{
		return lastName;
	}
	public int getEmployeeId()
	{
		return employeeId;
	}
	public double getSalary()
	{
		return salary;
	}
	
	// setters for firstName lastName employeeId and salary
	
	public Employee(String firstName, String lastName, int employeeId, double salary)
	{
		this.firstName = firstName;
		this.lastName = lastName;
		this.employeeId = employeeId;
		this.salary = salary;
	}
	
	// method that prints all account attributes
	void empAttributes()
	{
		System.out.println("First name: " + firstName);
		System.out.println("Last name: " + lastName);
		System.out.println("Employee ID: " + employeeId);
		System.out.println("Salary: " + salary);
	}
	
	
	

}
