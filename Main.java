// Custom Exceptions

class InvalidSeatException extends Exception {
    InvalidSeatException(String message) {
        super(message);
    }
}

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

class BookingNotFoundException extends Exception {
    BookingNotFoundException(String message) {
        super(message);
    }
}

class InvalidFareException extends Exception {
    InvalidFareException(String message) {
        super(message);
    }
}


// Passenger Class - Encapsulation

class Passenger {
    private String name;
    private int age;

    Passenger(String name, int age) throws InvalidAgeException {
        if (age < 5 || age > 100) {
            throw new InvalidAgeException("Invalid passenger age: " + age);
        }

        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}


// Booking Class

class Booking {
    private static int bookingIdCounter = 1000;
    private static int totalBookings = 0;

    private int bookingId;
    private Passenger passenger;
    private int seatNumber;
    private boolean windowSeat;
    private double fare;

    Booking(Passenger passenger, int seatNumber,
            boolean windowSeat, double fare) {

        this.bookingId = ++bookingIdCounter;
        totalBookings++;

        this.passenger = passenger;
        this.seatNumber = seatNumber;
        this.windowSeat = windowSeat;
        this.fare = fare;
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public static int getTotalBookings() {
        return totalBookings;
    }

    public static void decreaseBookingCount() {
        totalBookings--;
    }

    public void showBooking() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Passenger: " + passenger.getName());
        System.out.println("Age: " + passenger.getAge());
        System.out.println("Seat: " + seatNumber);
        System.out.println("Window Seat: " + windowSeat);
        System.out.println("Fare: " + fare);
    }
}


// Abstract Bus Class

abstract class Bus {

    protected String busNumber;
    protected String route;
    protected int seats;
    protected double baseFare;

    // Array of Objects
    protected Booking[] bookings;

    Bus(String busNumber, String route, int seats, double baseFare)
            throws InvalidFareException {

        if (baseFare <= 0) {
            throw new InvalidFareException(
                    "Fare must be greater than 0");
        }

        this.busNumber = busNumber;
        this.route = route;
        this.seats = seats;
        this.baseFare = baseFare;

        bookings = new Booking[seats];
    }

    // Abstract methods

    abstract double calculateFare();

    abstract void showBusDetails();


    // Method Overloading - 1
    public void bookTicket(String name, int seatNumber)
            throws Exception {

        Passenger passenger = new Passenger(name, 20);

        bookTicket(passenger, seatNumber, false);
    }


    // Method Overloading - 2
    public void bookTicket(String name, int seatNumber,
                           boolean windowSeat)
            throws Exception {

        Passenger passenger = new Passenger(name, 20);

        bookTicket(passenger, seatNumber, windowSeat);
    }


    // Method Overloading - 3
    public void bookTicket(Passenger passenger, int seatNumber,
                           boolean windowSeat)
            throws InvalidSeatException,
                   SeatAlreadyBookedException {

        if (seatNumber < 1 || seatNumber > seats) {
            throw new InvalidSeatException(
                    "Invalid seat number: " + seatNumber);
        }

        if (bookings[seatNumber - 1] != null) {
            throw new SeatAlreadyBookedException(
                    "Seat " + seatNumber + " is already booked.");
        }

        double fare = calculateFare();

        bookings[seatNumber - 1] =
                new Booking(passenger, seatNumber,
                            windowSeat, fare);

        System.out.println("Ticket booked successfully.");
        System.out.println("Booking ID: "
                + bookings[seatNumber - 1].getBookingId());
    }


    // Cancel Ticket

    public void cancelTicket(int bookingId)
            throws BookingNotFoundException {

        for (int i = 0; i < bookings.length; i++) {

            if (bookings[i] != null &&
                    bookings[i].getBookingId() == bookingId) {

                bookings[i] = null;

                Booking.decreaseBookingCount();

                System.out.println(
                        "Booking " + bookingId +
                        " cancelled successfully.");

                return;
            }
        }

        throw new BookingNotFoundException(
                "Booking ID " + bookingId + " not found.");
    }


    public void showBookings() {

        System.out.println("\n--- Bookings ---");

        boolean found = false;

        for (Booking booking : bookings) {

            if (booking != null) {
                booking.showBooking();
                System.out.println();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No bookings available.");
        }
    }
}


// AC Bus - Inheritance

class ACBus extends Bus {

    ACBus(String busNumber, String route,
          int seats, double baseFare)
            throws InvalidFareException {

        super(busNumber, route, seats, baseFare);
    }


    // Method Overriding

    @Override
    double calculateFare() {
        return baseFare + 200;
    }


    @Override
    void showBusDetails() {

        System.out.println("\n--- AC BUS ---");
        System.out.println("Bus Number: " + busNumber);
        System.out.println("Route: " + route);
        System.out.println("Seats: " + seats);
        System.out.println("Fare: " + calculateFare());
    }
}


// Non-AC Bus - Inheritance

class NonACBus extends Bus {

    NonACBus(String busNumber, String route,
             int seats, double baseFare)
            throws InvalidFareException {

        super(busNumber, route, seats, baseFare);
    }


    // Method Overriding

    @Override
    double calculateFare() {
        return baseFare;
    }


    @Override
    void showBusDetails() {

        System.out.println("\n--- NON-AC BUS ---");
        System.out.println("Bus Number: " + busNumber);
        System.out.println("Route: " + route);
        System.out.println("Seats: " + seats);
        System.out.println("Fare: " + calculateFare());
    }
}


// Main Class

public class Main {

    public static void main(String[] args) {

        try {

            // Creating buses

            Bus acBus =
                    new ACBus("AC101",
                            "Bangalore -> Delhi",
                            5,
                            800);

            Bus nonAcBus =
                    new NonACBus("NA202",
                            "Bangalore -> Chennai",
                            5,
                            500);


            // Runtime Polymorphism

            acBus.showBusDetails();
            nonAcBus.showBusDetails();


            // Booking using overloaded methods

            acBus.bookTicket("Abhinav", 1);

            acBus.bookTicket("Rahul", 2, true);


            Passenger p =
                    new Passenger("Amit", 21);

            nonAcBus.bookTicket(p, 3, false);


            System.out.println(
                    "\nTotal Bookings: "
                    + Booking.getTotalBookings());


            // Show bookings

            acBus.showBookings();
            nonAcBus.showBookings();


            // Cancel a ticket

            System.out.println("\nCancelling booking...");

            acBus.cancelTicket(1001);


            System.out.println(
                    "Total Bookings: "
                    + Booking.getTotalBookings());


            // Invalid seat

            try {

                acBus.bookTicket("Rohit", 10);

            } catch (InvalidSeatException e) {

                System.out.println(
                        "Exception: " + e.getMessage());

            } catch (Exception e) {

                System.out.println(
                        "Exception: " + e.getMessage());
            }


            // Already booked seat

            try {

                acBus.bookTicket("Vikas", 2);

            } catch (SeatAlreadyBookedException e) {

                System.out.println(
                        "Exception: " + e.getMessage());

            } catch (Exception e) {

                System.out.println(
                        "Exception: " + e.getMessage());
            }


            // Invalid age

            try {

                Passenger invalid =
                        new Passenger("Child", 2);

            } catch (InvalidAgeException e) {

                System.out.println(
                        "Exception: " + e.getMessage());
            }


            // Booking not found

            try {

                acBus.cancelTicket(9999);

            } catch (BookingNotFoundException e) {

                System.out.println(
                        "Exception: " + e.getMessage());
            }


            // Invalid fare

            try {

                Bus invalidBus =
                        new ACBus("AC999",
                                "Delhi -> Mumbai",
                                5,
                                -500);

            } catch (InvalidFareException e) {

                System.out.println(
                        "Exception: " + e.getMessage());
            }


        } catch (Exception e) {

            System.out.println(
                    "Exception: " + e.getMessage());
        }
    }
}