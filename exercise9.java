package Day3;

class Employee1{
	String employeeId;
	String employeeName;
	double salary;
	Employee1(String employeeId,
	String employeeName,
	double salary){
		this.employeeId=employeeId;
		this.employeeName=employeeName;
		this.salary=salary;
	}
void display() {
		System.out.println("EmployeeId:"+employeeId);
		System.out.println("EmployeeName:"+employeeName);
		System.out.println("EmployeeSalary:"+salary);
	}
	
}
public class exercise9 {

	public static void main(String[] args) {
	Employee1[] e= {new Employee1("yasi","f363",90000.0),
	new Employee1("dev","f090",70000.0),
	new Employee1("sruthi","f903",80000.0),
	new Employee1("divi","f863",3000.0),
new Employee1("vichu","f563",70000.0)};

	
	for(int i=0;i<e.length;i++) {
	if(e[i].salary>30000) {
		e[i].display();
	}
	}
	}

}
