import java.util.Scanner;

public class Task8_Consecutive_Duplicate_Remove {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (i == 0 || ch != str.charAt(i - 1)) {
                result += ch;
            }
        }

        System.out.println("String after removing consecutive duplicates: " + result);
        sc.close();

    }
}
