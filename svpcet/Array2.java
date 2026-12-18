package svpcet;

import java.util.*;
public class Array2 {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("pushpa");
		s.add("tulasi");		
		s.add("teju");
		s.add("sofiya");
		System.out.println("students"+s);
		System.out.println(s.get(0));
		s.set(1, "siri");
		System.out.println("students"+s);
		s.remove("sofiya");
		System.out.println("students"+s);
		System.out.println("size"+s.size());
		System.out.println("is pushpa present"+s.contains("pushpa"));
	}

}
