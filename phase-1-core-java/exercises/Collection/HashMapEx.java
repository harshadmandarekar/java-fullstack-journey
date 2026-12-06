package Collection;

import java.util.HashMap;
import java.util.Map;

class HashMapEx {
    public static void main(String[] args) {

        // 1. Create a HashMap: key = String (name), value = String (phone)
        Map<String,String> phoneBook = new HashMap<>();

        // 2. Put key-value pairs
        /*"Harshad"  → "9876543210"
           "Priya"    → "9123456789"
           "Rahul"    → "9988776655"*/
        phoneBook.put("Harshad"  ,"9876543210");
        phoneBook.put("Priya"  ,"9123456789");
        phoneBook.put("Rahul"  ,"9988776655");

        // 3. Get a value by key
        System.out.println("Harshad number is : "+phoneBook.get("Harshad"));

        // 4. What if the key does not exist? get() returns null
        System.out.println("unkonw number is : "+phoneBook.get("unknow"));

        // 5. Does the map contain a key?
        System.out.println("contain priya? : "+phoneBook.containsKey("Priya"));
        System.out.println("contain Rahul? : "+phoneBook.containsKey("Rahul"));

        // 6. How many entries?
        System.out.println("Total entries : "+phoneBook.size());

        // 7. Update a value (put with existing key overwrites)
        phoneBook.put("Harshad","9999999999");
        System.out.println("Updated Harshad Value is : "+phoneBook.get("Harshad"));

        // 8. Loop through all entries (THE correct way)
        for(Map.Entry<String, String> entry : phoneBook.entrySet())
            System.out.println(entry.getKey()+" → "+ entry.getValue());

        // 9. Loop through keys only
        System.out.println("--All keys--");
        for(String name : phoneBook.keySet())
            System.out.println(name);

        //10.Loop through keys only
        System.out.println("--All Values--");
        for(String number : phoneBook.values())
            System.out.println(number);

        // 11. Remove an entry
        phoneBook.remove("Rahul");
        System.out.println("After removing Rahul "+ phoneBook);

        // 12. Check if map is empty
        System.out.println("is empty "+phoneBook.isEmpty());

        System.out.println("------------------------------new changes------------------------------");

        //1 .Add two more people to the phone book ("Amit" → "9000000001", "Sneha" → "9000000002").
        phoneBook.put("Amit"  ,"9000000001");
        phoneBook.put("Sneha"  ,"9000000002");

        //1 Print the total size.
        System.out.println("Total size after change : "+ phoneBook.size());

        //2 . Change Priya's number using put(). Print Priya's new number.
        phoneBook.put("Priya","9888888888");
        System.out.println("updated number of Priya : "+phoneBook.get("Priya"));

        System.out.println("Rahule Existed? : "+phoneBook.containsKey("Rahul"));

        //Create a Map<String, Integer> called ages. Add three entries ("Harshad" → 25, "Priya" → 30, "Rahul" → 28).
        // Loop through and print "Name is X years old" for each entry. Use entrySet().

        System.out.println("------------------------------Created new Map age------------------------------");
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Harshad",25);
        ages.put("Priya",30);
        ages.put("Rahul",28);

        for(Map.Entry<String, Integer> age: ages.entrySet())
            System.out.println(age.getKey()+" is "+ age.getValue()+" years old");

        int totalAge = 0;
        for(int age : ages.values()){
            totalAge+=age;
        }
        System.out.println("Average age: " + (totalAge / ages.size()));

    }
}