import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        StringBuilder sb = new StringBuilder(text);
        for (int i = 0; i < sb.length(); i++) {
            char ch = sb.charAt(i);
            if (ch >= '0' && ch <= '9') {
                sb.setCharAt(i, '*');
            }
        }

        System.out.println("Result: " + sb.toString());

        scanner.close();
    }
}
