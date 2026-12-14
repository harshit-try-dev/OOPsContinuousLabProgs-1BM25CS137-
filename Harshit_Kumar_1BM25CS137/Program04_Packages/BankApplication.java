import transaction.Account;
import reports.TransactionReport;
import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Number: ");
        String number = sc.nextLine();
        System.out.print("Enter Opening Balance: ");
        Account account = new Account(number, sc.nextDouble());

        System.out.print("Enter amount to deposit: ");
        account.deposit(sc.nextDouble());

        System.out.print("Enter amount to withdraw: ");
        account.withdraw(sc.nextDouble());

        new TransactionReport().generate(account);
        sc.close();
    }
}
