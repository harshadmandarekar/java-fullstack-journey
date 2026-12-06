package Collection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class HashSteLesson {

    public static void main(String[] args) {

        // ---- HashSet: no order, no duplicates ----
        Set<String> fruits = new HashSet<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Banana");   // silently refused — no error, no duplicate
        fruits.add("Apple");  // silently refused

        System.out.println("HashSet : "+fruits);
        System.out.println("Size : "+fruits.size());

        // contains() — very fast, this is HashSet's superpower
        System.out.println("Contain Banana ? "+ fruits.contains("Banana"));
        System.out.println("Contain Mango ? "+ fruits.contains("Mango"));

        // add() returns boolean — true if it was added, false if already there
        boolean added = fruits.add("Banana");
        System.out.println("Try to add banana again, will it added? "+added);

        // Remove cherry
        fruits.remove("Cherry");
        System.out.println("After remove cherry"+fruits);

        // ---- LinkedHashSet: preserves insertion order ----

        Set<String> orderedFruits = new LinkedHashSet<>();
        orderedFruits.add("Cherry");
        orderedFruits.add("Apple");
        orderedFruits.add("Banana");
        orderedFruits.add("Banana");// refuse

        System.out.println("LinkedHashSet "+orderedFruits);

        // ---- TreeSet: sorted ----
        Set<String> shortedFruit = new TreeSet<>();
        shortedFruit.add("Cherry");
        shortedFruit.add("Apple");
        shortedFruit.add("Banana");
        shortedFruit.add("Apple");

        System.out.println("Shorted ThreeSet "+shortedFruit);

        // ---- Looping ----
        for(String fruit :fruits)
            System.out.println(fruit);

    }
}
