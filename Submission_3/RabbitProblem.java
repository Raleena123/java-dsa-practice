import java.util.Scanner;

public class RabbitProblem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number of months
        System.out.print("Enter number of months: ");
        int months = input.nextInt();

        // Start with one pair of rabbits
        int previous = 1;
        int current = 1;

        if (months <= 0) {
            System.out.println("Invalid number of months");
        } else if (months == 1 || months == 2) {
            System.out.println("Rabbit pairs: 1");
        } else {
            // Calculate the rabbit pairs for each month
            for (int month = 3; month <= months; month++) {
                int next = previous + current;
                previous = current;
                current = next;
            }

            System.out.println("Rabbit pairs: " + current);
        }

        input.close();
    }
}
