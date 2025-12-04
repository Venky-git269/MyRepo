import java.util.HashMap;
import java.util.Map;

public class FindDuplicateValues
{
    public static void main(String[] args) {

        String str = "programming";

        Map<Character,Integer> charCountMap = new HashMap<Character, Integer>();

        for (char ch : str.toCharArray()) {
            charCountMap.put(ch,charCountMap.getOrDefault(ch,0) + 1);
        }

        System.out.println("All character counts:");
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            if(entry.getValue() > 1) {
                System.out.println(entry.getKey());
            }
        }
    }
}
