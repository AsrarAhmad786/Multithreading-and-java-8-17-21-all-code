package com.nt.sealed;

import java.util.Scanner;

public class Test {
public static void main(String [] args) {
	System.out.println("1:cat,2:dog,3:cow");
	Scanner sc=new Scanner(System.in);
	String s=sc.nextLine();
	//use pattern maching switch
	switch(s.toLowerCase()) {
	case "dog"->{
	 Animal dog = new Dog();
          dog.eats(dog);
          break;
	}
	case "cat"->{
     Animal cat = new Cat();
       cat.eats(cat);
       break;
	}
	case "cow"->{
     Animal cow = new Cow();
       cow.eats(cow);
       break;
       
       }
	default ->{System.out.println("wrion input");}
	}
       
     
}}
