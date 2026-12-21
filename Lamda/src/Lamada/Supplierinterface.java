package Lamada;

import java.util.function.Supplier;
import java.util.Random;
public class Supplierinterface {
	public static void main(String[] args) {
		Supplier<Integer> random=() ->new Random().nextInt(1000000);
		System.out.println(random.get());
	}

}
