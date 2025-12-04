package Java8.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class CollectorsGrouping {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Ram", "Sam", "Ram", "Kiran");

        Map<String, Long> freq = names.stream()
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));

        System.out.println(freq);

        /// Distinct Count

        List<Integer> nums = Arrays.asList(1, 2, 2, 3, 4, 4);
        long count = nums.stream()
                .distinct()
                .count();
        System.out.println(count);


        //FlatMap
        List<List<Integer>> list = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4)
        );

        List<Integer> flat = list.stream()
                .flatMap(List::stream)
                .toList();

        System.out.println(flat);

        //FindFirst
        List<Integer> numbers = Arrays.asList(10, 20, 30);
        Optional<Integer> first = numbers.stream().findFirst();
        System.out.println(first.get());

        //FindAny
        Optional<Integer> firstAny = numbers.stream().findAny();
        System.out.println(firstAny.get());

        //Reduce

        List<Integer> numbs = Arrays.asList(1, 2, 3, 4);
        int sum = numbs.stream()
                .reduce(0, Integer::sum);
        System.out.println(sum);
        //Custom Sorted

        List<String> lnames = Arrays.asList("Ravi", "Ajay", "Kiran");
        List<String> sorted = lnames.stream()
                .sorted((a, b) -> b.compareTo(a))
                .toList();
        System.out.println(sorted);
    }
}
