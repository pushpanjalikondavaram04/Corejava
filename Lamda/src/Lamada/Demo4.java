package Lamada;

interface Messages{
	void show();
}
public class Demo4 {
	public static void main(String[] args) {
		Messages m=() -> {
        System.out.println("Hello Pushpa");			
		};
		m.show();
	}

}
