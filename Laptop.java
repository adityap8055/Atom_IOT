    class Laptop {
    String brand;
    String model;
    int ram;
    int storage;

    public void turnOn() {
        System.out.println(brand + " turned on!");
    }

    public void start() {
        System.out.println("Laptop started");
    }

    public static void main(String[] args) {
        Laptop myLaptop = new Laptop();   // create object

        myLaptop.brand = "Dell";
        myLaptop.model = "Inspiron";
        myLaptop.ram = 16;
        myLaptop.storage = 512;

        myLaptop.turnOn();
        myLaptop.start();

        System.out.println("Brand: " + myLaptop.brand);
        System.out.println("Model: " + myLaptop.model);
        System.out.println("RAM: " + myLaptop.ram + " GB");
        System.out.println("Storage: " + myLaptop.storage + " GB");
    }
}
