package practice;


import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class MergeNames {

    public static String[] uniqueNames(String[] names1, String[] names2) {
        // Use a HashSet to store unique names
        Set<String> uniqueNames = new HashSet<>();
        
        // Add names from both arrays
        uniqueNames.addAll(Arrays.asList(names1));
        uniqueNames.addAll(Arrays.asList(names2));
        
        // Convert the Set back to an array
        return uniqueNames.toArray(new String[0]);
    }

    public static void main(String[] args) {
        String[] names1 = new String[]{"Ava", "Emma", "Olivia"};
        String[] names2 = new String[]{"Olivia", "Sophia", "Emma"};
        
        // Call the uniqueNames method and print the result
        System.out.println(String.join(", ", MergeNames.uniqueNames(names1, names2)));
    }
}


