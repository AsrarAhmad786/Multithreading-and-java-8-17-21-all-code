package functional_interface.suplier;

import java.util.Arrays;
import java.util.function.Supplier;

public class Test4_suplaer_le {

	public static void main(String[] args) {
		 Supplier<Integer> s=()->3;
		 Supplier<Double> s1=()->34.67;
		 Supplier<String> s2=()->"asrar";
		 Supplier<int[]> s3=()->new int[] {1,3,7,54,8,9,52};
		 Supplier<Boolean>s4=()->true;
		  
		 int a=s.get();
		 System.out.println(a);
		 
		 //same both assing direct sopln
		 System.out.println(s1.get());
		 System.out.println(s2.get());
		 System.out.println(Arrays.toString(s3.get()));
		 System.out.println(s4.get());

	}

}
