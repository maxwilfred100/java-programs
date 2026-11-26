public class EmployeeInfo {
    private String employeeName;
    private int employeeID;
    private double basicSalary;

    public EmployeeInfo(String employeeName, int employeeID, double basicSalary) {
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
        System.out.println("EmployeeInfo name;" + employeeName);
        System.out.println("EmployeeInfo ID;" + employeeID);
        System.out.println("Basic salary;" +basicSalary);
        System.out.println("total salary;" + calculateSalary());
        System.out.println();
    }

    public static void main(String[] args) {
        EmployeeInfo e1 = new EmployeeInfo("baraka majid", 10001, 600000);
        EmployeeInfo e2 = new EmployeeInfo("Debora Mgheni", 10002, 800000);
        EmployeeInfo e3 = new EmployeeInfo("Aisha Juma", 10003,900000);

        e1.displayEmployeeDetails();
        e2.displayEmployeeDetails();
        e3.displayEmployeeDetails();
        
    }
    
}
