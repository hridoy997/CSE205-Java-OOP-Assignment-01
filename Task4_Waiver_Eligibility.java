import java.util.Scanner;

public class Task4_Waiver_Eligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double cgpa;
        int credits;

        System.out.print("Enter CGPA: ");
        cgpa = sc.nextDouble();

        System.out.print("Enter completed credits: ");
        credits = sc.nextInt();

        if (credits >= 30 && cgpa >= 3.8) {

            if (cgpa >= 3.8 && cgpa <= 3.89) {
                System.out.println("The student is eligible for a waiver of 25 percent");
            }
            else if (cgpa >= 3.90 && cgpa <= 3.94) {
                System.out.println("The student is eligible for a waiver of 50 percent");
            }
            else if (cgpa >= 3.95 && cgpa <= 3.99) {
                System.out.println("The student is eligible for a waiver of 75 percent");
            }
            else if (cgpa == 4.00) {
                System.out.println("The student is eligible for a waiver of 100 percent");
            }

        } else {
            System.out.println("The student is not eligible for a waiver");
        }

        sc.close();
    }
}