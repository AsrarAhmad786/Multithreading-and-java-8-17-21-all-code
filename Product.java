
package genric.proj.inventrymanage;

import java.util.ArrayList;
import java.util.List;
 
public class Product<T> {
	private T id;
	private String name;
	private Double price;
	public Product(T id, String name, Double price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}
	public T getId() {return id;}
	public String getname() {return name;}
	public Double getprice() {return price;}
	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", price=" + price + "]";
	}

}

 class Inventorty<T> {
	private List<Product<T>> list=new ArrayList<>();
	void addproduct(Product<T>  product) {
		list.add(product);
		System.out.println(product.getname());
	}
	void removeproduct(T id) {
		list.removeIf(p-> p.getId().equals(p));
		System.out.println(((Product<T>) id).getId());
	}
	
	void showproduct() {
		 for(Product<T> ver:list) {
			 System.out.println(ver);
		 }
	}
	
}
 
 class Electronics<T> extends Product<T>{
  private int weranty;
	public Electronics(T id, String name, Double price) {
		super(id, name, price);
		this.weranty=weranty;	 
	}
	@Override
	public String toString() {
		return "Electronics [weranty=" + weranty + "]";
	}
	
 }
 
 class Grocery<T> extends Product<T>{
  private int months;
	public Grocery(T id, String name, Double price) {
		super(id, name, price);
		this.months=months;
	}
	@Override
	public String toString() {
		return "Grocery [months=" + months + "]";
	}
	
	 
 }
 
 class Test{
	 public static void main(String[] args) {
		 Inventorty inventorty = new Inventorty();
		 Product<Integer> p=new Electronics<>(123,"dell",124635.26);
		 Product<Integer> q=new Grocery<>(1,"milk",123.4);	
		 Product<Integer> q1=new Grocery<>(2,"milk",123.4);	
		 Product<Integer> q11=new Grocery<>(4,"milk",123.4);	
		 inventorty.addproduct(p);
		 
		inventorty.removeproduct(2);
	 }
 }
