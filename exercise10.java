package Day3;
abstract class Person2{
	String name;
	int age;
	Person2(String name,int age){
		this.name=name;
		this.age=age;
	}
	abstract void display() ;
}
interface salarycalculate{
	void calculateSalary();
}
class Employee2 extends Person2 implements  salarycalculate{
String empid;
double salary;
Employee2(String name,int age,String empid,double salary){
	super(name,age);
	this.empid=empid;
	this.salary=salary;
}
@Override
void display() {
	System.out.println("Employee name:"+name);
	System.out.println("Employee age:"+age);
	
}
@Override
public void calculateSalary() {
	System.out.println("Employee id:"+empid);
	System.out.println("Employee salary:"+salary);
	
}
}
public class exercise10{
	public static void main(String[] args) {
		Employee2 emp=new Employee2("yasi",18,"f363",4000.00);
		emp.display();
		emp.calculateSalary();
	}
}