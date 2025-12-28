package arraysAndStrings;

import java.util.HashMap;
import java.util.Map;

public class IsUniqueString {
    public static void main(String[] args) {

        String str = "Patiala";

        Map<Character, Integer> charCount = new HashMap<>();

        for (Character c : str.toLowerCase().toCharArray()){
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }

        boolean isUnique = true;
        for (Map.Entry<Character, Integer> entry : charCount.entrySet()){
            if (entry.getValue() > 1){
                isUnique = false;
                break;
            }
        }
        System.out.printf("String has all unique characters: " + isUnique);
    }
}
