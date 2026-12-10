import java.util.Scanner;

public class practical5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String str = sc.nextLine();

        System.out.println("Length: " + str.length());
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());

        System.out.print("Enter the position of the character: ");
        int pos = sc.nextInt();

        if (pos >= 0 && pos < str.length()) {
            System.out.println("Character: " + str.charAt(pos));
        } else {
            System.out.println("Invalid position!");
        }

        sc.nextLine();

        System.out.print("Enter another String to compare: ");
        String str2 = sc.nextLine();

        if (str.equals(str2)) {
            System.out.println("Both Strings are equal.");
        } else {
            System.out.println("Both Strings are not equal.");
        }

        System.out.print("Enter the starting position for substring: ");
        int start = sc.nextInt();

        if (start >= 0 && start <= str.length()) {
            System.out.println("Substring: " + str.substring(start));
        } else {
            System.out.println("Invalid position!"); 
        }

        System.out.print("Enter an integer for boxing: ");
        int a = sc.nextInt();

        Integer obj = a;

        System.out.println("Boxing: " + obj);

        int b = obj;

        System.out.println("Unboxing: " + b);
        System.out.println("All operations completed successfully.");

        sc.close();
    }
}