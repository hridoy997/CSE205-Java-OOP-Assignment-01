import java.util.Scanner;

public class Task2_Largest_Number {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int  num1, num2, num3, largest;

        System.out.printf("Enter the first number: ");
        num1 = sc.nextInt();
        System.out.printf("Enter the second number: ");
        num2 = sc.nextInt();
        System.out.printf("Enter the third number: ");
        num3 = sc.nextInt();

        if (num1 >= num2 && num1 >= num3) {
            largest = num1;
        } else if (num2 >= num1 && num2 >= num3) {
            largest = num2;
        } else {
            largest = num3;
        }

        System.out.printf("The largest number among %d, %d, and %d is: %d", num1, num2, num3, largest);
        sc.close();
    }
}