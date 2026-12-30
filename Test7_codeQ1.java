package functional_interface.consumer;

import java.util.function.Function;

public class Test7_codeQ1 {

	public static void main(String[] args) {
		 Function<int[],Integer> f1=(ai)->{
			 int Sum=ai[0];
		 for(int i=1;i<ai.length;i++) {
			 Sum+=ai[i];
		 }
		return Sum;
		 };
		 int sum=f1.apply(new int[] {4,5,7,8,4,56});
		 System.out.println(sum);
		 
		// String concatination***************************************
		 Function<String[],String> f2=(ai1)->{
			 String s1 = null;
			 for(String s:ai1) {
				  s1=s;
			 }	       
			return s1;
		 };
		 String sd=f2.apply(new String[] {"raja","sonu","nomu","tomy"});
		 System.out.println(sd);
	}

}
