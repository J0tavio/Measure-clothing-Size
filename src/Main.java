import services.SizeCalculatorService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SizeCalculatorService sizeCalculatorService = new SizeCalculatorService();
        String choice = null;

        System.out.println("Welcome to the size calculator");

        do {
            System.out.println("""
                    
                    Which piece of clothes do you want to calculate ? 
                    1 - Upper size(T-shirts/blouses)
                    2 - Lower size(Pants/shorts)
                    3 - Exit
                    Make your choice: """);

            choice = input.nextLine();

            switch (choice) {
                case "1":
                    double b, s;
                    System.out.println("Enter the size of the upper clothes: ");
                    System.out.print("Bust: ");
                    b = Double.parseDouble(input.nextLine());
                    System.out.print("Shoulder: ");
                    s = Double.parseDouble(input.nextLine());

                    System.out.println("Your upper size: " + sizeCalculatorService.calculateUpperSize(b, s));
                    break;
                case "2":
                    double w, h;
                    System.out.println("Enter the size of the lower clothes: ");
                    System.out.print("Waist: ");
                    w = Double.parseDouble(input.nextLine());
                    System.out.print("Hip: ");
                    h = Double.parseDouble(input.nextLine());

                    System.out.println("Your lower size: " + sizeCalculatorService.calculateLowerSize(w, h));
                    break;
                case "3":
                    System.out.println("Goodbye!!!");
                    choice = "Exit";
                    break;
                default:
                    System.out.println("\nInvalid choice.");
                    break;
            }
        } while (!choice.equalsIgnoreCase("Exit"));
    }
}
