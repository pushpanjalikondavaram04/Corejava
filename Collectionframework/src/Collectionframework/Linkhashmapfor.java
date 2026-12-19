package Collectionframework;

import java.util.LinkedHashMap;

public class Linkhashmapfor {
	public static void main(String[] args) {
		LinkedHashMap<Integer, String> students=new LinkedHashMap<>();
		students.put(101,"Pushpa");
		students.put(102,"Siri");
		students.put(103,"Thanu");
		students.put(104,"Ramya");
		Object[] keys=students.keySet().toArray();
		for(int i=0;i<keys.length;i++) {
			Integer key=(Integer)keys[i];
			String values=students.get(key);
			System.out.println("Id" + key + "Name" + values);
		}
		
	}

}
