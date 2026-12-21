package Lamada;

import java.util.function.Consumer;
public class Consumerfinterface {
	public static void main(String[] args) {
	Consumer<String> s= name -> System.out.println("Student" + name);
	s.accept("Pushpanjali");
	
   }
}