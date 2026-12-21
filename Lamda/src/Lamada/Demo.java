package Lamada;


public class Demo {
    public static void main(String[] args) {
    	Runnable r=() -> {
    		System.out.println("Hello java");
    	};
    	r.run();
    }
}
