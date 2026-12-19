import java.util.Scanner;

class BankApp {

    public static void searchAccount(BankAccount[] accounts, String target) {
        boolean found = false;

        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i].getAccNo().equalsIgnoreCase(target)) {
                System.out.println("Account found:");
                accounts[i].display();
                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("Account not found.");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        BankAccount[] accounts = new BankAccount[3];
        accounts[0] = new BankAccount("A001", "Amina", 50000);
        accounts[1] = new BankAccount("A002", "Brian", 120000);
        accounts[2] = new BankAccount("A003", "Grace", 30000);

        int choice;

        do {
            System.out.println("\n1. Display all");
            System.out.println("2. Search");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < accounts.length; i++) {
                        accounts[i].display();
                    }
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    String acc = input.next();
                    searchAccount(accounts, acc);
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    String wAcc = input.next();
                    boolean found = false;

                    for (int i = 0; i < accounts.length; i++) {
                        if (accounts[i].getAccNo().equalsIgnoreCase(wAcc)) {
                            System.out.print("Enter amount to withdraw: ");
                            double amount = input.nextDouble();
                            accounts[i].withdraw(amount);
                            found = true;
                            break;
                        }
                    }

                    if (found == false) {
                        System.out.println("Account not found.");
                    }
                    break;

                case 4:
                    System.out.println("Program ended.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }
}

class BankAccount {
    private String accNo;
    private String owner;
    private double balance;

    BankAccount(String accNo, String owner, double balance) {
        this.accNo = accNo;
        this.owner = owner;
        this.balance = balance;
    }

    String getAccNo() {
        return accNo;
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds.");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal successful. New balance: " + balance);
        }
    }

    void display() {
        System.out.println(accNo + "  " + owner + "  " + balance);
    }
}
