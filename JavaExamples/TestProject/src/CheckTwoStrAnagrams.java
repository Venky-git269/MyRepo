import java.util.Arrays;

public class CheckTwoStrAnagrams {
    public static void main(String[] args) {

        String s1 = "listen";
        String s2 = "silent";

        char[] char1 = s1.toCharArray();
        char[] char2 = s2.toCharArray();

        Arrays.sort(char1);
        Arrays.sort(char2);

        if (Arrays.equals(char1,char2)){
            System.out.println("Two Strings are Anagram");
        }
        else{
            System.out.println("Two Strings are not Anagram");
        }
    }
}
