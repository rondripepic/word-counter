import java.util.Scanner;
import java.util.Arrays;


public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String input = "";
        int count = 0;
        String temp = "";
        System.out.print("Enter a string to count the number of characters: ");
        input = scanner.nextLine();
        count = input.length();
        String[] chars = new String[count];
        for (int i = 0; i < count; i++) {
            temp = input.substring(i, i + 1);
            chars[i] = temp;
        }
        System.out.println("The number of characters in the string is: " + count);
        count = chars.length;
        for (int i = 0; i < count / 2; i++) {
            temp = chars[count - 1 - i];
            chars[count - 1 - i] = chars[i];
            chars[i] = temp;
        }
        input = String.join("", chars);
        System.out.println("The string in reverse is: " + input);
    }
}
