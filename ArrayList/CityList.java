package ArrayList;

import java.util.ArrayList;

public class CityList {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>();

        cities.add("Mumbai");
        cities.add("Pune");
        cities.add("Kolhapur");
        cities.add("Sangli");
        cities.add("Nagpur");

        System.out.println("Size of List = " + cities.size());
    }
}