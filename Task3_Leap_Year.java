import java.util.Scanner;

public class Task3_Leap_Year {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int year;

        System.out.printf("Enter a year: ");
        year = sc.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.printf("%d is a leap year.", year);
        } else {
            System.out.printf("%d is not a leap year.", year);
        }
        sc.close();
    }
}
