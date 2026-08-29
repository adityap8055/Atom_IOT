class BankAccount {

    private String name;
    private int age;
    private double balance;

    public BankAccount(String name, int age, double balance) {
        this.name = name;
        this.age = age;
        this.balance = balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(name + " deposited ₹" + amount + ". New balance: ₹" + balance);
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
            System.out.println(name + " cannot withdraw more than ₹" + limit + " at once.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance. Current balance: ₹" + balance);
        } else {
            balance -= amount;
            System.out.println(name + " withdrew ₹" + amount + ". Remaining balance: ₹" + balance);
        }
    }
}

public class BankAccount {
    public static void main(String[] args) {
        BankAccount abhishek = new BankAccount("Abhishek", 25, 2000);
        BankAccount anu = new BankAccount("Anu", 20, 1500);

        abhishek.deposit(500);
        abhishek.withdraw(1200); // exceeds limit
        abhishek.withdraw(800);  // valid

        anu.deposit(300);
        anu.withdraw(600); // exceeds limit
        anu.withdraw(400); // valid
    }
}
class GpayAccount{

//String accname;
//int accId;
//int balanca;

    public void pay(){
        // amount is debited from the account
    }
}
