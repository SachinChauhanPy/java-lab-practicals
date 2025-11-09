import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collections;

public class ArrayListClassDemo {
    
    public static void main(String[] args) {
        demonstrateBasicArrayList();
        
        demonstrateArrayListOperations();
        
        demonstrateAddRemove();
        
        demonstrateSearchSort();
        
        demonstrateIteration();
    }
    
    public static void demonstrateBasicArrayList() {
        System.out.println("--- Basic ArrayList Operations ---\n");
        
        ArrayList<Integer> list = new ArrayList<>();
        
        System.out.println("Adding elements: 10, 20, 30, 40, 50");
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        
        System.out.println("ArrayList: " + list);
        System.out.println("Size: " + list.size());
        System.out.println("Capacity: Internal");
        
        System.out.println("\nElement at index 0: " + list.get(0));
        System.out.println("Element at index 2: " + list.get(2));
        System.out.println("Element at index 4: " + list.get(4));
        
        System.out.println("\nIs 30 present: " + list.contains(30));
        System.out.println("Index of 40: " + list.indexOf(40));
        System.out.println();
    }
    
    public static void demonstrateArrayListOperations() {
        System.out.println("--- ArrayList Add Operations ---\n");
        
        ArrayList<String> fruits = new ArrayList<>();
        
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
        
        System.out.println("\nAdding another fruit at end");
        fruits.add("Pineapple");
        System.out.println("After adding Pineapple: " + fruits);
        
        System.out.println("\nAdding all elements from another list");
        ArrayList<String> moreFruits = new ArrayList<>();
        moreFruits.add("Grapes");
        moreFruits.add("Watermelon");
        fruits.addAll(moreFruits);
        System.out.println("After addAll: " + fruits);
        System.out.println();
    }
    
    public static void demonstrateAddRemove() {
        System.out.println("--- ArrayList Remove Operations ---\n");
        
        ArrayList<Integer> numbers = new ArrayList<>();
        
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
        
        System.out.println("\nRemoving first occurrence of 400");
        boolean removed400 = numbers.remove(Integer.valueOf(400));
        System.out.println("Removed: " + removed400);
        System.out.println("List: " + numbers);
        
        System.out.println("\nRemoving all elements");
        numbers.clear();
        System.out.println("List after clear: " + numbers);
        System.out.println("Is empty: " + numbers.isEmpty());
        System.out.println();
    }
    
    public static void demonstrateSearchSort() {
        System.out.println("--- ArrayList Search and Sort ---\n");
        
        ArrayList<Integer> numbers = new ArrayList<>();
        
        System.out.println("Adding: 50, 20, 80, 10, 40");
        numbers.add(50);
        numbers.add(20);
        numbers.add(80);
        numbers.add(10);
        numbers.add(40);
        
        System.out.println("Original List: " + numbers);
        
        System.out.println("\nSorting in ascending order");
        Collections.sort(numbers);
        System.out.println("Sorted List: " + numbers);
        
        System.out.println("\nSearching for 40");
        int index = Collections.binarySearch(numbers, 40);
        System.out.println("Index of 40: " + index);
        
        System.out.println("\nReversing the list");
        Collections.reverse(numbers);
        System.out.println("Reversed List: " + numbers);
        
        System.out.println("\nFinding max and min");
        System.out.println("Max element: " + Collections.max(numbers));
        System.out.println("Min element: " + Collections.min(numbers));
        System.out.println();
    }
    
    public static void demonstrateIteration() {
        System.out.println("--- Iteration Methods ---\n");
        
        ArrayList<String> colors = new ArrayList<>();
        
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
        
        System.out.println("\nUsing for loop:");
        for (int i = 0; i < colors.size(); i++) {
            System.out.println("  Index " + i + ": " + colors.get(i));
        }
        
        System.out.println("\nUsing while loop:");
        int i = 0;
        while (i < colors.size()) {
            System.out.println("  " + colors.get(i));
            i++;
        }
    }
}
