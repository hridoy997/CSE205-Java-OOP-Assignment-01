import java.util.Scanner;

public class Task1_Student_ID_Lest_Two_Digit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int studentID, lastDigits, secondLast ;

        System.out.printf("Enter the student ID : ");
        studentID = sc.nextInt();

        lastDigits = studentID % 10;
        secondLast = (studentID / 10) % 10;

        System.out.println("The last digits of the student ID is : " + lastDigits);
        System.out.println("The second last digits of the student ID is : " + secondLast);
        sc.close();

    }   
}