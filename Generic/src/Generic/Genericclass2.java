package Generic;
class Box1<T,P> {
    private T value;
    private P name;
    public void setValue(T value,P name) {
        this.value = value;
        this.name = name;
    }
    public T getValue() {
        return value;
    }
    public P getname() {
    	return name;
    }
}
public class Genericclass2 {
    public static void main(String[] args) {
    	Box1<Integer,String> b1 = new Box1<>();
        b1.setValue(100,"Pushpa");
        System.out.println(b1.getValue());
        System.out.println(b1.getname());
        Box1<String, Integer> b2 = new Box1<>();
        b2.setValue("Siri", 4000);
        System.out.println(b2.getValue());
        System.out.println(b2.getname());
    }
}