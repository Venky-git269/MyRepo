public class ReverseStr {
    public static void main(String[] args) {
        String str = "Venkat";
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        System.out.println("Reversed: " + reversed);

        if(str.equals(reversed)){
            System.out.println("palindrome");
        }
        else{
            System.out.println("Not palindrome");
        }
    }
}