public class StudentInfo {
    private String name;
    private String registrationNumber;
    private String course;

    public StudentInfo(String name, String registrationNumber, String course) {
        this.name = name;
        this.registrationNumber = registrationNumber;
        this.course = course;
    }

    public void displayDetails() {
        System.out.println("name: " + name);
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("course: " + course);
        System.out.println();
    }

    public static void main(String[] args) {
        StudentInfo s1 = new StudentInfo("Juma Ali", "REG/001/2026", "Computer Science");
        StudentInfo s2 = new StudentInfo("Amina Said", "REG/002/2026", "Information Technology");

        s1.displayDetails();
        s2.displayDetails();
    }
}