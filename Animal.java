package com.nt.sealed;

import java.util.Scanner;
//sealed class
public  abstract sealed  class Animal  permits Dog,Cat,Cow {
	Scanner sc=new Scanner(System.in);
public void eats(Animal a) {
	System.out.println("enter same animal name ");
	  String s=sc.nextLine();
	  switch(s.toLowerCase()) {
	  
	  case "cow"->{ if(a instanceof Cow) {
		  ((Cow) a).eat();
		  ((Cow) a).sound();
	  }
	  else {
          throw new IllegalArgumentException(
              "Error: Object is not Cow!"
          );
      }}
	  case "dog"->{ if(a instanceof Dog) {
		  ((Dog) a).eat();
		  ((Dog) a).sound();}
	  else {
          throw new IllegalArgumentException(
              "Error: Object is not dog!"
          );
      }}
	  case "cat"->{ if(a instanceof Cat) {
		  ((Cat) a).eat();
		  ((Cat) a).sound();}
	  else {
          throw new IllegalArgumentException(
              "Error: Object is not cat!"
          );
      }}
	  default ->{System.out.println("not valid input");}
		  
	  }
}
}
