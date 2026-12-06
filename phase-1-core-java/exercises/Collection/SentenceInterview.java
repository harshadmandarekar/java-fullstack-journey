package Collection;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SentenceInterview {

    public static void main(String[] args) {
        //The interview classic: given String sentence = "the cat the dog the cat bird",
        // split it into words (sentence.split(" "))
        // and use a HashSet to find how many unique words it has.
        // Expected: 4 unique words.

        String sentence = "the cat the dog the cat bird";

        String[] words = sentence.split(" ");

        Set<String> uniqueWords = new HashSet<>(Arrays.asList(words));
        System.out.println(uniqueWords);
    }
}
