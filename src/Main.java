import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Read Employee Details
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        String idStr = sc.nextLine();
        boolean isValid = EmployeeUtils.validateID(idStr);
        int id = isValid ? Integer.parseInt(idStr) : 0;

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        // 2. Create Employee and Show Details
        Employee emp = new Employee(id, name, dept);
        emp.showDetails();
        System.out.println("Valid ID: " + isValid);
        emp.module.showModule();

        // 3. Bonus Calculation
        emp.calculateBonus(5000);
        emp.calculateBonus(5000, 5);

        // 4. String Analysis
        System.out.print("Enter a sentence to reverse: ");
        String sentence = sc.nextLine();
        StringAnalyzer.analyze(sentence);

        // 5. 1D Array: Training Scores
        System.out.print("Enter number of training scores: ");
        int n = sc.nextInt();
        int[] scores = new int[n];
        System.out.println("Enter " + n + " scores:");
        for (int i = 0; i < n; i++) {
            scores[i] = sc.nextInt();
        }

        int sum = 0, max = scores[0], min = scores[0];
        for (int s : scores) {
            sum += s;
            if (s > max) max = s;
            if (s < min) min = s;
        }

        System.out.print("Scores: ");
        for (int s : scores) System.out.print(s + " ");
        System.out.printf("\nAverage: %.2f | Max: %d | Min: %d\n", (float) sum / n, max, min);

        // 6. 2D Array: Multiplication Table
        System.out.println("Multiplication Table:");
        int[][] table = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                table[i][j] = (i + 1) * (j + 1);
                System.out.print(table[i][j] + " ");
            }
            System.out.println();
        }

        // 7. Command-line Args: Sum of 3 Integers
        if (args.length >= 3) {
            try {
                int a = Integer.parseInt(args[0]);
                int b = Integer.parseInt(args[1]);
                int c = Integer.parseInt(args[2]);
                System.out.println("Sum from args: " + (a + b + c));
            } catch (NumberFormatException e) {
                System.out.println("Please pass 3 integers as command-line arguments.");
            }
        } else {
            System.out.println("Command-line arguments not passed.");
        }

        sc.close();
    }

}