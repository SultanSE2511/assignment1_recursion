import java.util.*;

class BankAccount {
    String accountNumber;
    String username;
    double balance;

    BankAccount(String accountNumber, String username, double balance) {
        this.accountNumber = accountNumber;
        this.username = username;
        this.balance = balance;
    }

    @Override
    public String toString() {
        return accountNumber + " - " + username + " - Balance: " + balance;
    }
}

public class Assignment2 {
    static LinkedList<BankAccount> accounts = new LinkedList<>();
    static Stack<String> history = new Stack<>();
    static Queue<String> billQueue = new LinkedList<>();
    static Queue<BankAccount> accountRequests = new LinkedList<>();

    public static void addAccount(String accNum, String user, double bal) {
        accounts.add(new BankAccount(accNum, user, bal));
    }

    public static void displayAccounts() {
        for (BankAccount acc : accounts) System.out.println(acc);
    }

    public static BankAccount searchByUsername(String user) {
        for (BankAccount acc : accounts) if (acc.username.equals(user)) return acc;
        return null;
    }

    public static void deposit(String user, double amount) {
        BankAccount acc = searchByUsername(user);
        if (acc != null) {
            acc.balance += amount;
            history.push("Deposit " + amount + " to " + user);
            System.out.println("New balance: " + acc.balance);
        }
    }

    public static void withdraw(String user, double amount) {
        BankAccount acc = searchByUsername(user);
        if (acc != null && acc.balance >= amount) {
            acc.balance -= amount;
            history.push("Withdraw " + amount + " from " + user);
            System.out.println("New balance: " + acc.balance);
        } else System.out.println("Insufficient funds!");
    }

    public static void lastTransaction() {
        if (!history.isEmpty()) System.out.println("Last transaction: " + history.peek());
    }

    public static void undoTransaction() {
        if (!history.isEmpty()) System.out.println("Undo - " + history.pop() + " removed");
    }

    public static void addBill(String bill) {
        billQueue.add(bill);
        System.out.println("Added: " + bill);
    }

    public static void processBill() {
        if (!billQueue.isEmpty()) System.out.println("Processing: " + billQueue.poll());
    }

    public static void requestAccount(BankAccount acc) {
        accountRequests.add(acc);
        System.out.println("Request submitted: " + acc.username);
    }

    public static void processRequest() {
        if (!accountRequests.isEmpty()) {
            BankAccount acc = accountRequests.poll();
            accounts.add(acc);
            System.out.println("Processed request: " + acc.username);
        }
    }

    public static void physicalAccounts() {
        BankAccount[] arr = {
                new BankAccount("3", "John", 100000),
                new BankAccount("4", "Mary", 120000),
                new BankAccount("5", "David", 90000)
        };
        for (BankAccount acc : arr) System.out.println(acc);
    }

    public static void menu() {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n1 - Enter Bank\n2 - Enter ATM\n3 - Admin Area\n4 - Exit");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.println("Bank Menu: 1-Open Account Request, 2-Deposit, 3-Withdraw");
                    int b = sc.nextInt();
                    if (b == 1) requestAccount(new BankAccount("6", "NewUser", 0));
                    if (b == 2) deposit("Sultan", 50000);
                    if (b == 3) withdraw("Marat", 20000);
                }
                case 2 -> {
                    System.out.println("ATM Menu: 1-Balance Enquiry, 2-Withdraw");
                    int a = sc.nextInt();
                    if (a == 1) displayAccounts();
                    if (a == 2) withdraw("Sultan", 10000);
                }
                case 3 -> {
                    System.out.println("Admin Menu: 1-Process Account Queue, 2-Process Bill Queue");
                    int ad = sc.nextInt();
                    if (ad == 1) processRequest();
                    if (ad == 2) processBill();
                }
            }
        } while (choice != 4);
    }

    public static void main(String[] args) {
        addAccount("1", "Sultan", 166000);
        addAccount("2", "Marat", 300000);
        displayAccounts();
        menu();
    }
}
