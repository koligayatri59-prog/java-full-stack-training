package ArrayList;

import java.util.ArrayList;

public class RetriveElement {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");

        System.out.println("Element at index 1: " + fruits.get(1));
    }
}