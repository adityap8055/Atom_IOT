public class PhonePeUser {

    private String name;
    private String phoneNumber;
    private String upiId;
    private double walletBalance;

    // Linked Bank Account
    private BankAccount bankAccount;

    // Constructor
    public PhonePeUser(String name, String phoneNumber,
                       String upiId, double walletBalance) {

        this.name = name;
        this.phoneNumber = phoneNumber;
        this.upiId = upiId;
        this.walletBalance = walletBalance;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getUpiId() {
        return upiId;
    }

    public double getWalletBalance() {
        return walletBalance;
    }
,
    // Bank Account Getter
    public BankAccount getBankAccount() {
        return bankAccount;
    }

    // Bank Account Setter
    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    // Add money to wallet
    public void addMoneyToWallet(double amount) {

        if (amount > 0 && bankAccount != null) {

            if (bankAccount.withdraw(amount)) {
                walletBalance = walletBalance + amount;

                System.out.println(
                        "₹" + amount + " added to wallet successfully."
                );
            }

        } else {
            System.out.println("Invalid amount or bank account not linked.");
        }
    }

    // Send money
    public void sendMoney(PhonePeUser receiver, double amount) {

        if (amount > 0 && walletBalance >= amount) {

            walletBalance = walletBalance - amount;
            receiver.walletBalance = receiver.walletBalance + amount;

            System.out.println(
                    "₹" + amount + " sent successfully to "
                            + receiver.getName()
            );

        } else {
            System.out.println("Insufficient wallet balance!");
        }
    }

    // Check Balance
    public void checkBalance() {

        System.out.println("\n--- Account Details ---");

        System.out.println("Name: " + name);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("UPI ID: " + upiId);
        System.out.println("Wallet Balance: ₹" + walletBalance);

        if (bankAccount != null) {
            System.out.println(
                    "Bank Balance: ₹" + bankAccount.getBalance()
            );
        }
    }

    // Main method
    public static void main(String[] args) {

        // Create bank accounts
        BankAccount bankA =
                new BankAccount("123456", "SBI", 2000);

        BankAccount bankB =
                new BankAccount("789012", "HDFC", 3000);

        // Create PhonePe users
        PhonePeUser userA =
                new PhonePeUser(
                        "Abhinav",
                        "9876543210",
                        "abhinav@upi",
                        0
                );

        PhonePeUser userB =
                new PhonePeUser(
                        "Rahul",
                        "9876501234",
                        "rahul@upi",
                        0
                );

        // Link bank accounts
        userA.setBankAccount(bankA);
        userB.setBankAccount(bankB);

        // Add ₹500 to User A wallet
        userA.addMoneyToWallet(500);

        // Send ₹200 from User A to User B
        userA.sendMoney(userB, 200);

        // Check final balances
        System.out.println("\nUser A:");
        userA.checkBalance();

        System.out.println("\nUser B:");
        userB.checkBalance();
    }
}