public class Student {
    private String name;
    private String registrationNumber;
    private String course;

    public Student(String name, String registrationNumber, String course) {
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
        Student s1 = new Student("Juma Ali", "REG/001/2026", "Computer Science");
        Student s2 = new Student("Amina Said", "REG/002/2026", "Information Technology");

        s1.displayDetails();
        s2.displayDetails();
    }
}