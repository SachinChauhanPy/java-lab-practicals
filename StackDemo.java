import java.util.Stack;

public class StackDemo {
    
    public static void main(String[] args) {
        demonstrateBasicStack();
        
        demonstrateStackOperations();
        
        reverseString();
        
        balancedParentheses();
    }
    
    public static void demonstrateBasicStack() {
        System.out.println("--- Basic Stack Operations ---\n");
        
        Stack<Integer> stack = new Stack<>();
        
        System.out.println("Pushing elements: 10, 20, 30, 40, 50");
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        
        System.out.println("Stack size: " + stack.size());
        System.out.println("Stack: " + stack);
        
        System.out.println("\nPeek (view top element without removing): " + stack.peek());
        System.out.println("Stack size after peek: " + stack.size());
        
        System.out.println("\nPopping elements:");
        while (!stack.empty()) {
            System.out.println("Popped: " + stack.pop());
        }
        
        System.out.println("Stack is empty: " + stack.empty());
        System.out.println();
    }
    
    public static void demonstrateStackOperations() {
        System.out.println("--- Stack Operations ---\n");
        
        Stack<String> stack = new Stack<>();
        
        System.out.println("Is empty: " + stack.isEmpty());
        
        System.out.println("Pushing: Apple, Banana, Cherry, Date");
        stack.push("Apple");
        stack.push("Banana");
        stack.push("Cherry");
        stack.push("Date");
        
        System.out.println("Stack: " + stack);
        System.out.println("Is empty: " + stack.isEmpty());
        System.out.println("Size: " + stack.size());
        
        System.out.println("\nSearching for 'Banana': " + stack.search("Banana"));
        System.out.println("Position from top: " + (stack.search("Banana")));
        
        System.out.println("\nRemoving element at search position");
        System.out.println("Removing: " + stack.pop());
        System.out.println("Stack after pop: " + stack);
        System.out.println();
    }
    
    public static void reverseString() {
        System.out.println("--- Reversing String using Stack ---\n");
        
        String str = "HELLO";
        Stack<Character> stack = new Stack<>();
        
        System.out.println("Original string: " + str);
        
        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }
        
        System.out.print("Reversed string: ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
        }
        System.out.println();
        System.out.println();
    }
    
    public static void balancedParentheses() {
        System.out.println("--- Check Balanced Parentheses ---\n");
        
        String[] expressions = {
            "((a+b)*c)",
            "((a+b)",
            "(a+b)*(c+d)",
            ")a+b("
        };
        
        for (String expr : expressions) {
            boolean isBalanced = checkBalanced(expr);
            System.out.println("Expression: " + expr + " -> Balanced: " + isBalanced);
        }
    }
    
    public static boolean checkBalanced(String expr) {
        Stack<Character> stack = new Stack<>();
        
        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);
            
            if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                if (stack.isEmpty()) {
                    return false;
                }
                stack.pop();
            }
        }
        
        return stack.isEmpty();
    }
}
