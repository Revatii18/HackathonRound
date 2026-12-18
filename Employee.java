package hacakthontka.dec17.com;

public class Employee {
    int employeeId;
    String employeeName;
    double basicSalary;

    public Employee() {
        super();
    }

    public Employee(int employeeId, String employeeName, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    public double calculateBonus() {
        return basicSalary * 0.10; 
    }

    public void display() {
        System.out.println("**************************");
        System.out.println("Employee Data : ");
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Calculated Bonus: " + calculateBonus());
    }
}

