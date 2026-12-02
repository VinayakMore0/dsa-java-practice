import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReverseWordsInAString {
    public static void main(String[] args) {
        String words = new String("   the   sky  is    blue");
        System.out.println(reverseWords(words));
    }
    public static String reverseWords(String s) {
        s = s.trim();
        List<String> wordList = Arrays.asList(s.split("\\s+"));

        Collections.reverse(wordList);
//        System.out.println(wordList);

        return String.join(" ", wordList);
    }
}
