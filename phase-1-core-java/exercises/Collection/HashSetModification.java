package Collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HashSetModification {

    public static void main(String[] args) {

//Create a Set<Integer> called numbers.
// Add 5, 10, 5, 15, 10, 20. Print the set and its size.
// Predict the size before you run it. Were you right? 3
        Set<Integer> numbers = new HashSet<>();
        numbers.add(5);
        numbers.add(10);
        numbers.add(5);
        numbers.add(10);
        numbers.add(20);

        System.out.println("Number size is "+numbers.size());

    }
}
