package svpcet;

import java.util.*;
public class Hashset {
	public static void main(String[] args) {
		Set<String> name=new HashSet<>();
		name.add("dog");
		name.add("pig");
		name.add("cat");
		System.out.println(name);
		System.out.println(name.contains("dog"));
		name.remove("dog");
		System.out.println(name);
		System.out.println(name.isEmpty());
		name.clear();
		System.out.println(name);
	}

}
