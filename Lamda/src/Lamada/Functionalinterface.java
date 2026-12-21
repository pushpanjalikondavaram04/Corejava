package Lamada;

@FunctionalInterface
interface Message{
	void show();
}
public class Functionalinterface {
	public static void main(String[] args) {
		Message m=new Message() {
			public void show() {
				System.out.println("i am pushpa");
			}
		};
		m.show();
	}

}
