package reports;

import transaction.Account;

public class TransactionReport {
    public void generate(Account account) {
        System.out.println("\n--- Transaction Report ---");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Balance        : Rs. " + account.getBalance());
    }
}
