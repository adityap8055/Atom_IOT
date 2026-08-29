import java.util.Scanner;

public class RestaurantMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("********************************");
        System.out.println(" Welcome to SWADIST Restaurant ");
        System.out.println("********************************");

        System.out.println("1. Veg Menu");
        System.out.println("2. Non-Veg Menu");
        System.out.println("3. Starter Menu");
        System.out.println("4. Dessert Menu");
        System.out.println("5. Chats Menu");        

        System.out.print("\nEnter your choice (1-5): ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("\nVeg Menu");
                System.out.println("1. Paneer Butter Masala");
                System.out.println("2. paneer Biryani");
                System.out.println("3. Masala Dosa");
                System.out.println("4. Idli");
                
            case 2:
                System.out.println("\nNon-Veg Menu");
                System.out.println("1. Chicken Biryani");
                System.out.println("2. Butter Chicken");
                System.out.println("3. Chicken Curry");
                System.out.println("4. Kebab");

                break;

            case 3:
                System.out.println("\nStarter Menu");
                System.out.println("1. French Fries");
                System.out.println("2. Spring Rolls");
                System.out.println("3. Chicken Wings");
                System.out.println("4. paneer chilly");
                break;

            case 4:
                System.out.println("\nDessert Menu");
                System.out.println("1. chocolate brownie fudge");
                System.out.println("2. Gulab Jamun");
                System.out.println("3. pasteries");
                System.out.println("4. gudbud");
                break;
            
            case 5:
                System.out.println("\nChats Menu");
                System.out.println("1. sev puri");
                System.out.println("2. dhai puri");
                System.out.println("3. samosa");
                System.out.println("4. vadapav");
                break;
            default:
                System.out.println("\nInvalid choice. Please enter a number between 1 and 5.");
        }

        sc.close();
    }
}