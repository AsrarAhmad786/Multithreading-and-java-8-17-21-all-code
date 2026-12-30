package functional_interface.consumer;

import java.util.function.Consumer;

public class Test_cosumer_le {
    public static void main(String[] args) {
        Consumer<String> c1 = val -> System.out.println(val);
        c1.accept("my name is  Fida");
        c1.accept("ia am from siwan bihar ");
        c1.accept("i am gresuate in HM");
        Consumer<Integer> c2=val->System.out.println(val);
        c1.accept("phone number");
        c2.accept(1233123);
        c1.accept("adddress =laxmipur");
        c1.accept("DOb=12/4/2000");
        Consumer<Double> c3=val->System.out.println(val);
        c3.accept(32423.34);
    }
}


