import java.util.Scanner;

public class EmailOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter email address: ");
        String input = sc.nextLine();
        String email = input.trim();

        if (email.indexOf('@') == -1) {
            System.out.println("Invalid email address.");
            return;
        }

        System.out.println("\nTrimmed email : " + email);
        System.out.println("Length        : " + email.length());

        String username = email.substring(0, email.indexOf('@'));
        String domain = email.substring(email.indexOf('@') + 1);
        System.out.println("Username      : " + username);
        System.out.println("Domain        : " + domain);

        if (domain.equalsIgnoreCase("bmsce.ac.in")) {
            System.out.println("Email belongs to the institution.");
        } else {
            System.out.println("Email does not belong to the institution.");
        }

        System.out.println("Lowercase     : " + email.toLowerCase());

        System.out.print("\nEnter prefix to check: ");
        String prefix = sc.nextLine();
        System.out.println("Starts with prefix      : " + email.startsWith(prefix));
        System.out.println("Ends with bmsce.ac.in   : " + email.toLowerCase().endsWith("bmsce.ac.in"));
        System.out.println("Updated email           : " + email.replace("bmsce.ac.in", "cse.bmsce.ac.in"));

        System.out.print("\nEnter sequence to search: ");
        String sequence = sc.nextLine();
        System.out.println("Contains sequence       : " + email.contains(sequence));

        System.out.print("\nEnter another email to compare: ");
        String second = sc.nextLine().trim();
        if (email.equalsIgnoreCase(second)) {
            System.out.println("Both email addresses are identical.");
        } else {
            System.out.println("Email addresses are different.");
        }
        sc.close();
    }
}
