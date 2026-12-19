import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter word: ");
        String word = scanner.next();

        StringBuilder sb = new StringBuilder(word);
        sb.reverse();

        System.out.println("Original: " + word);
        System.out.println("Reversed: " + sb.toString());

        scanner.close();
    }
}
