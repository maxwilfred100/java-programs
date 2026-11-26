public class Employee {
    private String employeeName;
    private int employeeID;
    private double basicSalary;

    public Employee(String employeeName, int employeeID, double basicSalary) {
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.basicSalary = basicSalary;
    }
    // method ya kuhesabu mshahara + bonus 10%
    public double calculateSalary() {
        double bonus = basicSalary * 0.1;
        return basicSalary + bonus;
    }

    public void displayEmployeeDetails() {
        System.out.println("Employee name;" + employeeName);
        System.out.println("Employee ID;" + employeeID);
        System.out.println("Basic salary;" +basicSalary);
        System.out.println("total salary;" + calculateSalary());
        System.out.println();
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("baraka majid", 10001, 600000);
        Employee e2 = new Employee("Debora Mgheni", 10002, 800000);
        Employee e3 = new Employee("Aisha Juma", 10003,900000);

        e1.displayEmployeeDetails();
        e2.displayEmployeeDetails();
        e3.displayEmployeeDetails();
        
    }
    
}
