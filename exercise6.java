package Day3;

interface Payment{
	void makePayment(double amount);
}
class UPIPayment implements Payment{
	@Override
public	void makePayment(double amount) {
		System.out.println("The upi payment amount:"+amount);
	}
}
class CardPayment implements Payment{
	@Override
public	void makePayment(double amount) {
		System.out.println("The upi payment amount:"+amount);
	}
}
public class exercise6{
	public static void main(String[] args) {
		Payment p=new UPIPayment();
		p.makePayment(50000.0);
		Payment c=new CardPayment();
		c.makePayment(60000.0);
	}
}