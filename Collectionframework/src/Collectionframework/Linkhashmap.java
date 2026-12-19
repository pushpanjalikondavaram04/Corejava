package Collectionframework;

import java.util.LinkedHashMap;
import java.util.Map;
public class Linkhashmap {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String>s=new LinkedHashMap<>();
		s.put(101,"siri");
		s.put(102,"Pushpa");
		s.put(103,"Thanu");
		s.put(104,"sofiya");
		System.out.println(s.containsKey(103));
		System.out.println(s.containsValue("Pushpa"));
		System.out.println(s.size());
		s.remove(104);
		System.out.println(s.getOrDefault(103,"Not found"));
		System.out.println(s.replace(102,"Ramya"));
		System.out.println(s);
		System.out.println(s.isEmpty());
		s.clear();
		System.out.println("After Clear: " + s);
        System.out.println("Is Empty After Clear: " + s.isEmpty());
	}

}
