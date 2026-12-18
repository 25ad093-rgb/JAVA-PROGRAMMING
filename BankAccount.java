class BankAccount {
    String accountHolder;
    int accountNumber;
    double balance;
    void display() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();
        b1.accountHolder = "Arun";
        b1.accountNumber = 12345;
        b1.balance = 50000;
        b1.display();
    }
}

