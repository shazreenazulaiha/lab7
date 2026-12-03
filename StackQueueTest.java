import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class StackQueueTest {

    // Hasilkan teks stack (atas ke bawah) dalam format "[ I Q E ]".
    public static String stackToString(Stack<Character> stack) {
        StringBuilder sb = new StringBuilder("[ ");
        for (int i = stack.size() - 1; i >= 0; i--) {
            sb.append(stack.get(i)).append(" ");
        }
        sb.append("]");
        return sb.toString();
    }

    // Hasilkan teks queue (depan ke belakang) dalam format "[ S A Y ]".
    public static String queueToString(Queue<Character> queue) {
        StringBuilder sb = new StringBuilder("[ ");
        for (Character ch : queue) {
            sb.append(ch).append(" ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number of test cases:");
        int testCases = Integer.parseInt(input.nextLine().trim());

        for (int t = 0; t < testCases; t++) {
            System.out.println("Enter string:");
            String line = input.nextLine().trim();

            Stack<Character> stack = new Stack<Character>();
            Queue<Character> queue = new LinkedList<Character>();

            for (int i = 0; i < line.length(); i++) {
                char ch = line.charAt(i);

                if (Character.isLetter(ch)) {
                    stack.push(ch);
                } else if (ch == '*') {
                    if (!stack.isEmpty()) {
                        queue.add(stack.pop()); // Pop dari stack, kemudian enqueue.
                    }
                }
            }
            System.out.println(stackToString(stack) + " " + queueToString(queue));
        }
        input.close();
    }
}