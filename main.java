package java3;

public class main {
	
	public static void main(String[] args){
		
		Employee employee2 = new Employee("Mike", "Tyson", 325, 4000.35);
		String firstName = employee2.getFirstName();
		System.out.println(firstName);
		
		Employee employee = new Employee("Albert", "Einstein", 1111, 5000.75);
		employee.empAttributes();
		
		manager m = new manager("Benjamin", "Frenklin", 100, 7000.23, "Cashier");
		m.employeeAttributes();
		
		}

}
