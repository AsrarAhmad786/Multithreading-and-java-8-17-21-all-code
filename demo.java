package generics;

public class demo {
	public static <T> show(T o) {
		System.out.println(o);
		return o;
	}

}
class Simple{
	public static void main(String args []) {
		demo d=new demo();
		d.show(2);
		d.show("asrar");
		d.show(213.33);
		d.show('s');
	}

}
