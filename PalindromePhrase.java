import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class PalindromePhrase {

    // Semak palindrom menggunakan Stack dan Queue serentak.
    public static boolean isPalindrome(String text) {
        Stack<Character> stack = new Stack<Character>();
        Queue<Character> queue = new LinkedList<Character>();

        // Ambil huruf dan nombor sahaja, abaikan huruf besar/kecil dan tanda baca.
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                ch = Character.toLowerCase(ch);
                stack.push(ch);
                queue.add(ch);
            }
        }

        // Stack keluarkan dari belakang, queue keluarkan dari depan.
        while (!stack.isEmpty()) {
            char fromStack = stack.pop();
            char fromQueue = queue.remove();
            if (fromStack != fromQueue) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number of test cases:");
        int testCases = Integer.parseInt(input.nextLine().trim());

        for (int t = 0; t < testCases; t++) {
            System.out.println("Enter string:");
            String line = input.nextLine();

            if (isPalindrome(line)) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
        input.close();
    }
}