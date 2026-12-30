package functional_interface.code;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class Student implements Comparable<Student> {
      private int sno;
      private String name;
      private String course;
      private Double fee;
      
	public Student() {
		System.out.println("0 param constructer");
	}
	

	public Student(int sno, String name, String course, Double fee) {
		super();
		System.out.println("param constructor");
		this.sno = sno;
		this.name = name;
		this.course = course;
		this.fee = fee;
	}


	public int getSno() {
		return sno;
	}

	public void setSno(int sno) {
		this.sno = sno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public Double getFee() {
		return fee;
	}

	public void setFee(Double fee) {
		this.fee = fee;
	}

	public static void main(String[] args) {
//		Supplier<Student[]> s1 = () -> {
//	        return new Student[]{
//	            new Student(1, "sana", "java", 2343.34),
//	            new Student(2, "saba", "python", 4543.34),
//	            new Student(3, "rahul", "spring", 6343.34),
//	            new Student(4, "aman", "java", 7343.34)
//	        };
//	    };
//	    Student[] stu=s1.get();
//	    for(Student a:stu) {
//	    	System.out.println(a);
//	    }
		Supplier<Student[]> ai = () -> {
		    List<Student> list = new ArrayList<>();
		    list.add(new Student(1, "sana", "java", 2343.34));
		    list.add(new Student(2, "sonu", "js", 4543.34));
		    list.add(new Student(3, "monu", "python", 56343.34));
		    list.add(new Student(4, "faiz", "cyber", 6343.34));
		    list.add(new Student(5, "tony", "ML", 75643.34));
		    list.add(new Student(6, "khaja", "AI", 978343.34));
		    list.add(new Student(7, "haji", "dsa", 1343.34));

		    return list.toArray(new Student[0]);  // ✔ Fixed
		};
		 Student[] stu=ai.get();
		    for(Student a:stu) {
		    	System.out.println(a);
		    }


	}


	@Override
	public int compareTo(Student o) {
		 
		return 0;
	}


	@Override
	public String toString() {
		return "Student [sno=" + sno + ", name=" + name + ", course=" + course + ", fee=" + fee + "]";
	}
	

	 

}
