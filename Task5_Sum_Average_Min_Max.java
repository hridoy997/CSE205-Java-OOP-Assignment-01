import java.util.Scanner;

public class Task5_Sum_Average_Min_Max {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0, min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter number " + i + ": ");
            int n = sc.nextInt();
            sum += n;
            if (n < min) min = n;
            if (n > max) max = n;
        }

        double avg = sum / 10.0;

        System.out.println("Sum = " + sum);
        System.out.println("Minimum = " + min);
        System.out.println("Maximum = " + max);
        System.out.println("Average = " + avg);

        sc.close();
    }
}
