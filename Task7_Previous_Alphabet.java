import java.util.Scanner;

public class Task7_Previous_Alphabet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character: ");
        String str = sc.nextLine();
        String s = str.toLowerCase();

        String result = "";

        for (int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(ch == 'a') {
                result += 'z';
            } else {
                result += (char)(ch - 1);
            }
        }

        System.out.println("Previous Alphabet String: " + result);
        sc.close();

    }
}
