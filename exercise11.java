package Day3;

public class exercise11 {

	public static void main(String[] args) {
	String name="yasikaa Thiagarajan";
	String email="yasi@company.com";
	String department="it";
	
	System.out.println("Name after removed the unwanted space:"+name.replace(" ",""));
	System.out.println("uppercase name:"+name.toUpperCase());

	System.out.println("uppercase name:"+name.toLowerCase());
	System.out.println("length of the name:"+name.length());
	if(email.contains("@")&&email.contains("company")&&email.contains(".")) {
		System.out.println("Valid email");
	}
	else {
		System.out.println("Invalid email");
	}
if(name.charAt(0)=='a'){
	System.out.println("it contains a");
	}
else {
	System.out.println("it doesnt contains a");
}


System.out.println("Repalce with underscore:"+name.replace(" ","_"));
if(department.equals("CSE")) {
	System.out.println("Same");
}
else {
	System.out.println("Not Same");
}
	}}
