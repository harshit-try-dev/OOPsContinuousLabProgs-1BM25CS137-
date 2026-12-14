import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String usn;
    String name;
    Integer marks;
    Result status;

    Student(String usn, String name, int marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks;          // autoboxing: int to Integer
    }

    void calculateResult() {
        int m = marks;               // unboxing: Integer to int
        if (m == -1) {
            status = Result.ABSENT;
        } else if (m >= 40) {
            status = Result.PASS;
        } else {
            status = Result.FAIL;
        }
    }

    void display() {
        System.out.println("\n--- Examination Result ---");
        System.out.println("USN : " + usn);
        System.out.println("Name : " + name);
        System.out.println("Marks : " + marks);
        System.out.println("Result Status : " + status);
    }
}

public class ExamResultSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student USN: ");
        String usn = sc.nextLine();
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks (0-100, or -1 if Absent): ");
        int marks = sc.nextInt();

        if (marks < -1 || marks > 100) {
            System.out.println("Invalid marks.");
        } else {
            Student s = new Student(usn, name, marks);
            s.calculateResult();
            s.display();
        }
        sc.close();
    }
}
