package arraysAndStrings;

import java.util.HashMap;
import java.util.Map;

public class IsPermutation {
    public static void main(String[] args) {
        String str1 = "aabcdefe";
        String str2 = "abacdfee";

        Map<Character, Integer> charChount = new HashMap<>();
        for (char c : str1.toCharArray()){
            charChount.put(c, charChount.getOrDefault(c, 0) + 1);
        }
        System.out.printf(charChount.toString());

        for (char c : str2.toCharArray()){
            charChount.put(c, charChount.getOrDefault(c, 0) - 1);
        }
        System.out.printf(charChount.toString());

        boolean isPermutation = true;
        if (str1.length() != str2.length()){
            isPermutation = false;
        }
        if (str1.length() == str2.length()){
            for (Map.Entry<Character, Integer> character : charChount.entrySet()){
                if (character.getValue() > 0){
                    isPermutation = false;
                    break;
                }

            }
        }

        System.out.printf("Is permutation: " + isPermutation);
    }
}
