import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 3;

        String[] names = new String[count];
        int[] ages = new int[count];
        int[] grades = new int[count];

        for (int i = 0; i < count; i++) {
            System.out.print("Enter student " + (i + 1) + " name: ");
            names[i] = scanner.nextLine();

            System.out.print("Enter age: ");
            ages[i] = scanner.nextInt();

            int grade;
            while (true) {
                System.out.print("Enter grade (0-100): ");
                grade = scanner.nextInt();
                if (grade >= 0 && grade <= 100) {
                    break;
                }
                System.out.println("Invalid grade. Must be between 0 and 100.");
            }
            grades[i] = grade;
            scanner.nextLine();
        }

        StringBuilder report = new StringBuilder();
        report.append("===== STUDENT REPORT =====\n");

        int sum = 0;
        for (int i = 0; i < count; i++) {
            report.append(i + 1)
                    .append(". ")
                    .append(names[i])
                    .append(" | Age: ")
                    .append(ages[i])
                    .append(" | Grade: ")
                    .append(grades[i])
                    .append("\n");
            sum += grades[i];
        }

        double average = (double) sum / count;
        report.append(String.format("Average grade: %.2f", average));

        String output = report.toString();
        System.out.println(output);

        scanner.close();
    }
}
