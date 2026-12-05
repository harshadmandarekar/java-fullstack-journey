package Collection;

import java.util.ArrayList;
import java.util.List;

class ArrayListEx {
    public static void main(String[] args) {

        List<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Banana");

        System.out.println("Fruits 1 index "+fruits.get(1));
        System.out.println("Fruits contain cherry "+ fruits.contains("Cherry"));

        System.out.println("----------------Loop through List-------------------");


        for(int i=0;i< fruits.size();i++)
            System.out.println("index "+i + ":"+ fruits.get(i));

        System.out.println("----------------Enhance For Loop through List-------------------");

        for(String fruit : fruits)
            System.out.println(fruit);

        System.out.println("-------------remove banana-----------------");

        fruits.remove("Banana");
        System.out.println(fruits);

        System.out.println("---------------remove by index---------------");

        fruits.remove(0);
        System.out.println(fruits);

        System.out.println("---------------check empty or not ---------------");
        System.out.println("is empty = "+fruits.isEmpty());

        System.out.println("---------------clearing everything---------------");
        fruits.clear();
        System.out.println("After Clear = "+fruits);
        System.out.println("is empty = "+fruits.isEmpty());

        // Added extras
        fruits.add("Mango");
        fruits.add("orange");

        System.out.println("Full list "+fruits);
        System.out.println("Fruits Size "+fruits.size());


        for (String fruit : fruits)
            if(fruit.startsWith("B"))
                System.out.println(fruit);

        fruits.remove("Cherry");
        System.out.println(fruits);

        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        int sum =0;
       for(int number : numbers)
        {
            sum= sum + number;
        }
        System.out.println(sum);

    }
}