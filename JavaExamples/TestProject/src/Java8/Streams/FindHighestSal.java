package Java8.Streams;

import Model.Employee;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FindHighestSal {
    public static void main(String[] args) {

        Employee e = new Employee();
        e.setId(1);
        e.setName("bala");
        e.setSalary(56668);

        Employee e1 = new Employee();
        e1.setId(1);
        e1.setName("rohit");
        e1.setSalary(20000);

        Employee e2 = new Employee();
        e2.setId(1);
        e2.setName("mohit");
        e2.setSalary(30000);

        List<Employee> empList = new ArrayList<>();
        empList.add(e);
        empList.add(e1);
        empList.add(e2);

        System.out.println("-----------Get Highest salary emp details --------------");
        List<Employee> highSalary = empList.stream()
                .filter(e3 -> e3.getSalary() > 50000)
                .toList();

        for (Employee emp : highSalary){
            System.out.println(emp.getSalary());
        }
        System.out.println(" -------------------------------------");

        System.out.println("----------Sorted the emp details --------------");
        List<Employee> sorted = empList.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .toList();

        for (Employee emp : sorted){
            System.out.println(emp.getId()+"::"+emp.getName()+":::"+emp.getSalary());
        }
        System.out.println(" -------------------------------------");

        System.out.println("---------Max Salary Emp details --------------");
        Employee max = empList.stream()
                .max(Comparator.comparing(Employee::getSalary))
                .get();

        System.out.println(max.getId()+"::"+max.getName()+":::"+max.getSalary());
        System.out.println(" -------------------------------------");

        System.out.println("---------Min Salary Emp details --------------");
        Employee min = empList.stream()
                .min(Comparator.comparing(Employee::getSalary))
                .get();

        System.out.println(min.getId()+"::"+min.getName()+":::"+min.getSalary());
        System.out.println(" -------------------------------------");
    }
}
