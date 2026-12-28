import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter string: ");
        String word = scanner.nextLine();

        StringBuilder sb = new StringBuilder(word);
            String reversed = sb.reverse().toString();

           if (word.equals(reversed)) {
            System.out.println("This is a Palindrome.");
            } 
            else {
                System.out.println("This is not a Palindrome.");
            }

           scanner.close();
        }
    }