import java.util.LinkedList;
import java.util.Iterator;

public class LinkedListClassDemo {
    
    public static void main(String[] args) {
        demonstrateBasicLinkedList();
        
        demonstrateLinkedListOperations();
        
        demonstrateAddRemove();
        
        demonstrateIteration();
    }
    
    public static void demonstrateBasicLinkedList() {
        System.out.println("--- Basic LinkedList Operations ---\n");
        
        LinkedList<Integer> list = new LinkedList<>();
        
        System.out.println("Adding elements: 10, 20, 30, 40, 50");
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        
        System.out.println("LinkedList: " + list);
        System.out.println("Size: " + list.size());
        
        System.out.println("\nFirst element: " + list.getFirst());
        System.out.println("Last element: " + list.getLast());
        System.out.println("Element at index 2: " + list.get(2));
        
        System.out.println("\nIs 30 present: " + list.contains(30));
        System.out.println("Index of 40: " + list.indexOf(40));
        System.out.println();
    }
    
    public static void demonstrateLinkedListOperations() {
        System.out.println("--- LinkedList Operations ---\n");
        
        LinkedList<String> fruits = new LinkedList<>();
        
        System.out.println("Adding fruits: Apple, Mango, Orange");
        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Orange");
        
        System.out.println("List: " + fruits);
        System.out.println("Size: " + fruits.size());
        System.out.println("Is empty: " + fruits.isEmpty());
        
        System.out.println("\nAdding at specific index");
        fruits.add(1, "Banana");
        System.out.println("After adding Banana at index 1: " + fruits);
        
        System.out.println("\nAdding at beginning");
        fruits.addFirst("Grapes");
        System.out.println("After addFirst: " + fruits);
        
        System.out.println("\nAdding at end");
        fruits.addLast("Pineapple");
        System.out.println("After addLast: " + fruits);
        System.out.println();
    }
    
    public static void demonstrateAddRemove() {
        System.out.println("--- Add and Remove Operations ---\n");
        
        LinkedList<Integer> numbers = new LinkedList<>();
        
        System.out.println("Adding: 100, 200, 300, 400, 500");
        numbers.add(100);
        numbers.add(200);
        numbers.add(300);
        numbers.add(400);
        numbers.add(500);
        
        System.out.println("List: " + numbers);
        
        System.out.println("\nRemoving element at index 2");
        int removed = numbers.remove(2);
        System.out.println("Removed: " + removed);
        System.out.println("List after remove: " + numbers);
        
        System.out.println("\nRemoving first element");
        int first = numbers.removeFirst();
        System.out.println("Removed first: " + first);
        System.out.println("List after removeFirst: " + numbers);
        
        System.out.println("\nRemoving last element");
        int last = numbers.removeLast();
        System.out.println("Removed last: " + last);
        System.out.println("List after removeLast: " + numbers);
        
        System.out.println("\nRemoving first occurrence of 300");
        boolean removed300 = numbers.remove(Integer.valueOf(300));
        System.out.println("Removed: " + removed300);
        System.out.println("List: " + numbers);
        System.out.println();
    }
    
    public static void demonstrateIteration() {
        System.out.println("--- Iteration Methods ---\n");
        
        LinkedList<String> colors = new LinkedList<>();
        
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");
        colors.add("Purple");
        
        System.out.println("Original List: " + colors);
        
        System.out.println("\nUsing for-each loop:");
        for (String color : colors) {
            System.out.println("  " + color);
        }
        
        System.out.println("\nUsing Iterator:");
        Iterator<String> iterator = colors.iterator();
        while (iterator.hasNext()) {
            System.out.println("  " + iterator.next());
        }
        
        System.out.println("\nUsing while loop with index:");
        int i = 0;
        while (i < colors.size()) {
            System.out.println("  Index " + i + ": " + colors.get(i));
            i++;
        }
        
        System.out.println("\nUsing for loop:");
        for (int j = 0; j < colors.size(); j++) {
            System.out.println("  " + colors.get(j));
        }
    }
}
