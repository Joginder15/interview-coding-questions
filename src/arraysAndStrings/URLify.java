package arraysAndStrings;

public class URLify {
    public static void main(String[] args) {
        String input = "Mr John Smith    ";
        String newInput = input.stripTrailing();

        String newStr = "";

        for (int i = 0; i < newInput.length(); i++){
            if (newInput.charAt(i) == ' '){
                newStr = newStr + "%20";
            } else {
                newStr = newStr + newInput.charAt(i);
            }
        }
        System.out.println(newStr);
    }
}
