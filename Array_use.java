package functional_interface.suplier;

import java.util.function.Supplier;

public class Array_use {

	public static void main(String[] args) {
		Supplier<int[]> a=()->{
			return new int[]{1,2,3,4,5,6};
		};
		   
      int[] s=a.get();
      for(int i:s) {
    	  System.out.println(i);
      }
	}	
	  
		 
	 
	
}
