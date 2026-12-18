package svpcet;

interface Anim{
	void sound();
	void eat();
}
class Tiger implements Anim{
	public void sound() {
		System.out.println("tiger roars");
	}
	public void eat() {
		System.out.println("tiger eats meat");
	}
}
	
public class Interface {
	public static void main(String[] args) {
		Tiger t=new Tiger();
		t.sound();
		t.eat();
	}
}

