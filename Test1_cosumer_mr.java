package functional_interface.consumer;

import java.util.function.Consumer;

public class Test1_cosumer_mr {

	public static void main(String[] args) {
		 Consumer<Integer> c1=System.out::println;
		 Consumer<String> c2=System.out::println;
		 Consumer<Double> c3=System.out::println;
		 c2.accept("sabbir");
		 System.out.println("roll");
		 c1.accept(2);
		 c2.accept("class=10");
		 c2.accept("nick name buffer");
		 c2.accept("love awantika");
		 System.out.println("phone number");
		 c1.accept(324363243);
		 System.out.println("sallary in LPA");
		 c3.accept(54234324.3);
		 c2.accept("villaage chakiya ");
		 c2.accept("dis->siwan bihar");
		 c2.accept("mind set gunda wala");

	}

}
