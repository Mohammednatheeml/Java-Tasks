package innerClassandCollection;

import java.util.ArrayList;

public class ArrayListDynamic {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Arun");
        students.add("Kumar");
        students.add("Rahul");
        students.add("Priya");
        students.add("David");

        for(int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i));
        }
    }
}
