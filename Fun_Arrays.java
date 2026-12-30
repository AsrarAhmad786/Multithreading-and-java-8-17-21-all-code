package functional_interface.function;

import java.util.function.Function;

public class Fun_Arrays {

	public static void main(String[] args) {
		 Function<int[],Integer> f=(ai)->{
			 int sum=ai[0];
			 for(int i=1;i<ai.length;i++) {
				 sum+=ai[i];
			 }
			 return sum;
		 };
		 int summ=f.apply( new int[]{1,3,4,5,6,7});
		 System.out.println("sum="+summ);
	}

}
