package Assessment;

import java.util.ArrayList;

// Sample usage
public class ArrayListCustom {
    public static void main(String... args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.toArray(); // Output: 1 2 3
        System.out.println("Get index 1: " + list.get(1)); // Output: 2
        System.out.println("Remove index 1: " + list.remove(1)); // Output: 2
        list.toArray(); // Output: 1 3
    }
}
