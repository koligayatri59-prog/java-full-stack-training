package ArrayList;

import java.util.ArrayList;

public class StudentNames {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        students.add("Ram");
        students.add("Shyam");
        students.add("Amit");
        students.add("Priya");
        students.add("Neha");

        for (String name : students) {
            System.out.println(name);
        }
    }
}