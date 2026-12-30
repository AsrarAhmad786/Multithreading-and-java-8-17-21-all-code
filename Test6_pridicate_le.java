package functional_interface.pridict;

import java.util.function.Predicate;

public class Test6_pridicate_le {

	public static void main(String[] args) {
		Predicate<Integer> p=(i)-> i<20;
		Predicate<Integer> p1=(r)->r%2==0;
		Predicate<String> p2=(s)->s=="raja";
		System.out.println(p.test(3));//true
		System.out.println(p1.test(80));//true
		System.out.println(p2.test("rajah"));//false
	}

}
