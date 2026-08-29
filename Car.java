import java.util.Scanner;9

class Car {

    String model = "BMW M3";
    int year = 2024;
    double topSpeed = 250;      
    double acceleration = 4.1;  
    double mileage = 12.5;     

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
 
        Car car = new Car();696
        System.out.println("===== CAR DETAILS =====");
        System.out.println("Model: " + car.model);
        System.out.println("Year: " + car.year);
        System.out.println("Top Speed: " + car.topSpeed + " km/h");
        System.out.println("Acceleration: " + car.acceleration + " seconds");
        System.out.println("Mileage: " + car.mileage + " km/l");

        System.out.print("\nEnter distance to travel (km): ");
        double distance = sc.nextDouble();

        double time = distance / car.topSpeed;

        double timeInMinutes = time * 60;

        System.out.println("\n===== TRAVEL INFORMATION =====");
        System.out.println("Distance: " + distance + " km");
        System.out.println("Estimated Time: " + timeInMinutes + " minutes");

        sc.close();
    }
}