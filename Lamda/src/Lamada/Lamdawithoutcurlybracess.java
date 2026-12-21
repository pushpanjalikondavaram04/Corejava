package Lamada;

interface Calculator{
	int multiply(int a,int b);
}
public class Lamdawithoutcuriybracess {
	public static void main(String[] args) {
		Calculator c=(a,b)-> a*b;
		System.out.println(c.multiply(10,10));
	}

}
