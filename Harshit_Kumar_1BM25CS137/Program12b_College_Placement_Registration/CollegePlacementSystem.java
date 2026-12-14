import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

class Student {
    String usn;
    String name;
    String branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String toString() {
        return usn + " | " + name + " | " + branch + " | " + cgpa;
    }
}

public class CollegePlacementSystem {
    static ArrayList<Student> list = new ArrayList<>();
    static HashMap<String, Student> map = new HashMap<>();

    static void register(Student s) {
        if (map.containsKey(s.usn)) {
            System.out.println(s.usn + " is already registered.");
            return;
        }
        list.add(s);
        map.put(s.usn, s);
        System.out.println(s.name + " registered successfully.");
    }

    static void search(String usn) {
        Student s = map.get(usn);
        if (s == null) {
            System.out.println(usn + " not found.");
        } else {
            System.out.println("Found: " + s);
        }
    }

    static void remove(String usn) {
        Student s = map.remove(usn);
        if (s == null) {
            System.out.println(usn + " not found.");
        } else {
            list.remove(s);
            System.out.println(usn + " removed successfully.");
        }
    }

    static void displayAll() {
        System.out.println("\n--- Registered Students ---");
        Iterator<Student> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    public static void main(String[] args) {
        register(new Student("1BM25CS001", "Aditi", "CSE", 9.1));
        register(new Student("1BM25CS002", "Rahul", "CSE", 8.4));
        register(new Student("1BM25IS003", "Sneha", "ISE", 8.9));
        displayAll();

        System.out.println();
        search("1BM25CS002");
        remove("1BM25CS002");
        search("1BM25CS002");
        displayAll();
    }
}
