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
