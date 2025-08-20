package java3;

public class manager extends Employee{
	String department;
	
	public manager(String firstName, String lastName, int employeeId, double salary, String department)
	{
		super(firstName, lastName, employeeId, salary);
		this.department = department;
	}
	void employeeAttributes()
	{
		super.empAttributes();
		System.out.println("Department: " + department);
	}

}
