package innerClassandCollection;

import java.util.HashMap;
import java.util.Map;

public class HashMapDynamic {
    public static void main(String[] args) {

        HashMap<Integer, String> employees = new HashMap<>();

        employees.put(101, "Arun");
        employees.put(102, "Kumar");
        employees.put(103, "Rahul");
        employees.put(104, "Priya");
        employees.put(105, "David");

        System.out.println("Employee Details:");

        for(Map.Entry<Integer, String> entry : employees.entrySet()) {

            System.out.println("ID: " + entry.getKey()
                    + " Name: " + entry.getValue());
        }
    }
}
