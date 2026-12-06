package Collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Language {

    public static void main(String[] args) {
        // Create a List<String> with these values: "java", "python", "java", "go", "python", "rust".
// Then create a HashSet from that list (use the constructor pattern I showed above) and print it.
// You should see 4 languages, not 6.
        List<String> languages = new ArrayList<>();
        languages.add("java");
        languages.add("python");
        languages.add("java");
        languages.add("go");
        languages.add("python");
        languages.add("rust");

        Set<String> uniqueLanguages = new HashSet<>(languages);
        System.out.println(uniqueLanguages);

    }
}
