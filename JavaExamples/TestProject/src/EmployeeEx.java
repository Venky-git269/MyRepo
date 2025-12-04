import java.util.HashMap;

public class EmployeeEx {
    private int id;
    private String name;

    // Setter and getter methods (omitted)
    public EmployeeEx(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public static void main(String[] args) {
        EmployeeEx e1 = new EmployeeEx(100, "John");
        EmployeeEx e2 = new EmployeeEx(101, "Adam");

        HashMap<EmployeeEx, String> hm = new HashMap<>();
        hm.put(e1, "Account");
        hm.put(e2, "Engineering");

        // e2.setName("Steve");
        System.out.println(hm.get(e2));
    }
}