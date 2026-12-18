package hacakthontka.dec17.com;

public class Manager extends Employee {
    String dept;

    public Manager() {
        super();
    }

    public Manager(int employeeId, String employeeName, double basicSalary, String dept) {
       
        super(employeeId, employeeName, basicSalary); 
        this.dept = dept;
    }

   
    public double calculateBonus() {
        return basicSalary * 0.20;
    }

    @Override
    public void display() {
        System.out.println("**************************");
        System.out.println("Manager Data : ");
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Department: " + dept);
        System.out.println("Calculated Bonus: " + calculateBonus());
    }

    public static void main(String[] args) {
       
        Employee emp = new Employee(101, "Revatii", 25000);
        Manager mgr = new Manager(102, "Ishita", 250000, "HR");

        emp.display();
        mgr.display();
    }
}

