import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Expedition expedition = new Expedition();
        boolean running = true;

        while (running) {
            System.out.println("=== Relic Expedition ===");
            System.out.println("1. New Game");
            System.out.println("2. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("New game selected.");
                    System.out.println("Current status: " + expedition.getStatus());
                    break;
                case "2":
                    running = false;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1 or 2.");
                    break;
            }
        }

        scanner.close();
    }
}