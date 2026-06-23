package Day3;

class calculator{
	int add(int a,int b) {
		return a+b;
	}
	int add(int a,int b,int c) {
		return a+b+c;
	}
	double add(double a,double b) {
		return a+b;
	}
}
public class exercise2{
	public static void main(String[] args) {
		calculator c=new calculator();
		System.out.println("Add1:"+c.add(20,30));
		System.out.println("Add2:"+c.add(20,30,80));
		System.out.println("Add3:"+c.add(20,70));
	}
}