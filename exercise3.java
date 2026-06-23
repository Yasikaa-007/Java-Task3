package Day3;

class Employee{
	void calculateSalary(){
		System.out.println("Calculated Salary:");
	}
}
class FullTimeEmployee extends Employee{
	Double salary;
	FullTimeEmployee(Double salary){
		this.salary=salary;
	}
	@Override
	void calculateSalary(){
		System.out.println("Fulltimeemployee Salary:"+salary);
	}
}
class PartTimeEmployee extends Employee{
	Double salary;
	PartTimeEmployee(Double salary){
		this.salary=salary;
	}
	@Override
	void calculateSalary(){
		System.out.println("Parttimeemployee Salary:"+salary);
	}
}
public class exercise3{
	public static void main(String[] args) {
		 FullTimeEmployee ft=new FullTimeEmployee(35000.0);
		 PartTimeEmployee pt=new  PartTimeEmployee(35000.0);
		 ft.calculateSalary();
		 pt.calculateSalary();
	}
}