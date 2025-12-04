import java.util.*;

public class RemoveDuplicatesInArray {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(5, 1, 2, 3, 3, 4, 2, 5, 6, 3);

        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();

        // Iterate using for loop
        for (Integer num : list) {
            if (!seen.add(num)) { // if already present
                duplicates.add(num); // add to duplicates
            }
        }

         //Display only duplicates
        for (Integer dup : duplicates) {
            System.out.print(dup + " ");
        }

//        int[] arr = {5, 1, 2, 3, 3, 4, 2, 5, 6, 3};
//
//        for(int i=0; i < arr.length; i++){
//
//            for(int j=i+1; j < arr.length; j++) {
//
//                if(arr[i] == arr[j]){
//                    if(arr[i] > 1){
//                    System.out.println("Print Duplicates..."+arr[j]);}
//            }
//            }
//        }
    }
}
