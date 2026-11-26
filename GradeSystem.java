import java.util.Scanner;
class student {
    String name;
    int marks;
    String grade;

    student(String name, int marks, String grade) {
        this.name = name;
        this.marks = marks;
        this.grade = grade;
    }
}

public class GradeSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your marks (0-100): ");
        int marks = scanner.nextInt();
        String grade;

        if (marks >= 75) {
            grade = "A";
        } else if (marks >= 65) {
            grade = "B+";
        } else if (marks >= 55) {
            grade = "B";
        } else if (marks >= 45) {
            grade = "C";
        } else if (marks >= 35) {
            grade = "D";
        } else {
            grade = "F";
        }
         System.out.println("name:" + name);
         System.out.println("marks:" + marks);
          System.out.println("grade:" + grade);

           scanner.close();
        
    }
      
}