package Day3;
class Person1{
	String name;
	int age;
	Person1(String name,int age){
		this.name=name;
		this.age=age;
	}
}
class Student extends Person1{
	String rollno;
	String department;
	Student(String name,int age,String rollno,String department){
		super(name,age);
		
		this.rollno=rollno;
		this.department=department;
	}
	void display() {
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("Roll No:"+rollno);
		System.out.println("Department:"+department);
	}
}
public class exercise4{
	public static void main(String[] args) {
     Student st=new Student("Yasi",18,"F363","It");
     st.display();
	}
}


