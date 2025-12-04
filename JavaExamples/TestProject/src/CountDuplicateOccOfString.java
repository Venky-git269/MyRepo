import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountDuplicateOccOfString {
    public static void main(String[] args) {

        String str = "programming";

        Map<Character,Integer> charCountMap = new HashMap<Character, Integer>();

        for (char ch : str.toCharArray()) {
            charCountMap.put(ch,charCountMap.getOrDefault(ch,0) + 1);
        }

//        System.out.println("All character counts:");
//        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
//            System.out.println(entry.getKey() + " : " + entry.getValue());
//        }

        System.out.println("Only Duplicates character counts:");
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            if(entry.getValue() > 1) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
       // Using Streams
        Map<Character, Long> result = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        result.entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .forEach(e -> System.out.println(e.getKey() + " : " + e.getValue()));

    }


}
