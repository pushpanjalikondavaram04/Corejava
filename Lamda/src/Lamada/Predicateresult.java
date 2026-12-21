package Lamada;

import java.util.function.Predicate;
public class Predicateresult {
	public static void main(String[] args) {
        Predicate<Integer> result= marks -> marks >=100;
        System.out.println("student 1" + result.test(30));
        System.out.println("student 2" + result.test(100));
	};

}
