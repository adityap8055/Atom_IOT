import java.util.Scanner;

public class SimpleInterestCal {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the Principal amount: ");
        double principal = scn.nextDouble();
        System.out.print("Enter the Rate of Interest (in %): ");
        double rate = scn.nextDouble();
        System.out.print("Enter the Time period (in years): ");
        double time = scn.nextDouble();
        double simpleInterest = (principal * rate * time) / 100;
        System.out.println("\n--- Calculation Summary ---");
        System.out.println("Principal Amount : " + principal);
        System.out.println("Interest Rate    : " + rate + "%");
        System.out.println("Time Duration    : " + time + " years");
        System.out.println("Simple Interest  : " + simpleInterest);
    }
}