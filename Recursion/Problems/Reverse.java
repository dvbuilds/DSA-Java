import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        System.out.print("Enter the string: ");
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        String rev = "";

        int idx = str.length()-1;

        while(idx >= 0) {
            rev += str.charAt(idx);
            idx--;
        }

        System.out.println("Reversed string is: " + rev);
        sc.close();
    }
}
