package Day3;
abstract class BankAccount{
	abstract void calculateSalary();
	void display() {
		System.out.println("Bank name:abc bank");
	}
}
class SavingsBank extends BankAccount{
	@Override
	void calculateSalary() {
		System.out.println("5% amount saved");
	}
}
class CurrentAccount extends BankAccount{
	@Override
	void calculateSalary() {
		System.out.println("10% amount saved");
	}
}
public class exercise5{
	public static void main(String[] args) {
		BankAccount b=new SavingsBank();
		b.display();
		b.calculateSalary();	
		BankAccount c=new CurrentAccount();
		c.display();
		c.calculateSalary();
	}
}