package CollectionFramework;

import java.util.HashSet;
import java.util.Set;

public class SetDemo {

	public static void main(String[] args) {
		Set<String> set =  new HashSet<String>();
		
		set.add(null);
		set.add("orange");
		set.add("orange");
		set.add("apple");
		set.add("mango");
		set.add("papaya");
		
		System.out.println(set);
		

	}

}
