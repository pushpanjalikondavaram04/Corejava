package Lamada;

import java.util.function.Consumer;
public class Consumerdemo1 {
	public static void main(String[] args) {
	Consumer<String> s= name -> System.out.println(name);
	s.accept("Pushpanjali");
	Consumer<Integer> i=marks -> System.out.println(marks);
	i.accept(85);
   }
}