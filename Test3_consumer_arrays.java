package functional_interface.consumer;

import java.util.function.Consumer;

public class Test3_consumer_arrays {

	public static void main(String[] args) {
		 Consumer<int[]> c1= val->{for(int i=0;i<val.length;i++) {System.out.println(val[i]);}};
		 Consumer<String[]> c2=val->{for(int i=0;i<val.length;i++) {System.out.println(val[i]);}};
		// c1.accept(new int[7]);
		 c1.accept(new int[] {23,4,6,23,4,5324,454,45,});
		 //c2.accept(new String[5]);
		 c2.accept(new String[] {"asrar","sabbir","kadir","sonu"});
		  
	}

}
