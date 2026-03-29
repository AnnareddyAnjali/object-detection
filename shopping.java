import java.util.Scanner;

public class shopping {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Main categories
        String[] categories = {"Statunary", "Laptops", "Mobiles", "Watches", "Cloths", "Juwellary"};
        String[][] brands = {
            {"Books", "Pens", "Pensiles", "Scales", "Painting sets"},
            {"Dell", "HP", "Apple"},
            {"Oppo", "Infinix", "Realme", "Redmi"},
            {"Rolex", "Casio", "Fossil", "firebolt"},
            {"Mens", "Womens", "Kids"},
            {"Hear Rings", "Chains", "Bracelates", "Bangles", "Rings", "Choukary's"}
        };

        // Display categories
        System.out.println("Welcome to Online Shopping");
        System.out.println("Please select a category:");

        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }

        // User selects a category
        int categoryChoice = scanner.nextInt();

        // Validate category choice
        if (categoryChoice < 1 || categoryChoice > categories.length) {
            System.out.println("Invalid selection. Please restart the application.");
            return;
        }

        // Display selected category brands
        System.out.println("You selected: " + categories[categoryChoice - 1]);
        System.out.println("Available brands:");

        String[] selectedBrands = brands[categoryChoice - 1];
        for (int i = 0; i < selectedBrands.length; i++) {
            System.out.println((i + 1) + ". " + selectedBrands[i]);
        }

        // User selects a brand
        int brandChoice = scanner.nextInt();

        // Validate brand choice
        if (brandChoice < 1 || brandChoice > selectedBrands.length) {
            System.out.println("Invalid selection. Please restart the application.");
        } else {
            System.out.println("You selected: " + selectedBrands[brandChoice - 1]);
            System.out.println("Thank you for shopping with us!");
        }

        scanner.close();
    }
}