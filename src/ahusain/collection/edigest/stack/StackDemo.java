package ahusain.collection.edigest.stack;

import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        stack.push("23456");
        stack.push("456");
        System.out.println(stack.peek());
        System.out.println(stack.pop());

        //LinkedList as Stack, we can use for single threaded environment
        // We can use also arraylist as stack but, explicit boiler plate code
    }
}
