import java.util.Scanner;

public class RemoveSpace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the string: ");
        String str = sc.nextLine();

        String newString = str.replaceAll(" ", "");

        System.out.println("New String: " + newString);

        sc.close();

    }
}
