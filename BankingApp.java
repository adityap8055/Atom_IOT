import java.util.Scanner;

class BankAccount {
    private String name;
    private int age;
    private double balance;

    public BankAccount(String name, int age, double balance) {
        this.name = name;
        this.age = age;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(name + " deposited Rs." + amount + ". New balance: Rs." + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        double limit = 0;

        if (name.equalsIgnoreCase("Abhishek")) {
            limit = 1000;
        } else if (name.equalsIgnoreCase("Anu")) {
            limit = 500;
        }

        if (amount > limit) {
            System.out.println(name + " cannot withdraw more than Rs." + limit + " at once.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance. Current balance: Rs." + balance);
        } else {
            balance -= amount;
            System.out.println(name + " withdrew Rs." + amount + ". Remaining balance: Rs." + balance);
        }
    }
}

public class BankingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount abhishek = new BankAccount("Abhishek", 25, 2000);
        BankAccount anu = new BankAccount("Anu", 20, 1500);

        // Example: interactive deposit and withdrawal for Abhishek
        System.out.print("Enter deposit amount for Abhishek: ");
        double depAbhi = sc.nextDouble();
        abhishek.deposit(depAbhi);

        System.out.print("Enter withdrawal amount for Abhishek: ");
        double witAbhi = sc.nextDouble();
        abhishek.withdraw(witAbhi);

        // Example: interactive deposit and withdrawal for Anu
        System.out.print("Enter deposit amount for Anu: ");
        double depAnu = sc.nextDouble();
        anu.deposit(depAnu);

        System.out.print("Enter withdrawal amount for Anu: ");
        double witAnu = sc.nextDouble();
        anu.withdraw(witAnu);

        sc.close();
    }
}
