package svpcet;
import java.util.*;
public class Hashmap {
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101,"Siri");
		s.put(102,"Pushpa");
		s.put(103,"Thanu");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("Pushpa"));
		System.out.println(s.size());
		s.remove("Siri");
		System.out.println(s);
	}
}