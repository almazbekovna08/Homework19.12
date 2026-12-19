import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder text = new StringBuilder("Hello");
        int choice = 0;

        while (choice != 6) {
            System.out.println("===== TEXT EDITOR =====");
            System.out.println("1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete character");
            System.out.println("4. Reverse text");
            System.out.println("5. Show text");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter text to append: ");
                String addition = scanner.nextLine();
                text.append(addition);
            } else if (choice == 2) {
                System.out.print("Enter position (0.." + text.length() + "): ");
                int pos = scanner.nextInt();
                scanner.nextLine();
                if (pos < 0 || pos > text.length()) {
                    System.out.println("Invalid position.");
                } else {
                    System.out.print("Enter text to insert: ");
                    String insertText = scanner.nextLine();
                    text.insert(pos, insertText);
                }
            } else if (choice == 3) {
                if (text.length() == 0) {
                    System.out.println("Text is empty.");
                } else {
                    System.out.print("Enter index (0.." + (text.length() - 1) + "): ");
                    int index = scanner.nextInt();
                    scanner.nextLine();
                    if (index < 0 || index >= text.length()) {
                        System.out.println("Invalid index.");
                    } else {
                        text.deleteCharAt(index);
                    }
                }
            } else if (choice == 4) {
                text.reverse();
            } else if (choice == 5) {
                System.out.println("Current text: " + text.toString());
            } else if (choice == 6) {
                System.out.println("Bye!");
            } else {
                System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}
