package Lamada;

import java.util.function.Function;

public class Functiondemo {
    public static void main(String[] args) {
        Function<String, String> s = name -> name.toLowerCase();
        System.out.println(s.apply("pushpa"));
        System.out.println(s.apply("sofiya"));
    }
}