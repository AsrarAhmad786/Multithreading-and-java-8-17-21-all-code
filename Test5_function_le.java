package functional_interface.function;

import java.util.function.Function;

public class Test5_function_le {

    public static void main(String[] args) {

        Function<Integer, String> f = (v) -> v + " sabbir";
        Function<String, Integer> f1 = (val) -> val.length();
        Function<String,Boolean> f2=(l)->l.isEmpty();
        Function<String,Boolean> f3=(k)->k.isBlank();
        
        String s=f.apply(23);
        int i=f1.apply("sakir ali");
        System.out.println(s);
        System.out.println(i);
        
      //same both assing direct sopln
        System.out.println(f.apply(10));         // Output: 10 sabbir
        System.out.println(f1.apply("Sabbir"));  // Output: 6
        System.out.println(f2.apply("sdsad"));//false
        System.out.println(f2.apply(""));   //true
        System.out.println(f2.apply("  "));//false
        System.out.println(f3.apply(""));//true
        System.out.println(f3.apply("  "));//true
        
    }
}
