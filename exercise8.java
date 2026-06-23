package Day3;
interface College{
	String collegeName="KCE";
	
}
class Student1 implements College{
	String name;
	String id;
	Student1(String name,String id){
		this.name=name;
		this.id=id;
	}
public void display() {

	System.out.println("Your collegename:"+collegeName);
		System.out.println("Your name:"+name);
		System.out.println("Your id:"+id);
	}
	
}
public class exercise8{
	public static void main(String[] args) {
		Student1 s=new Student1("yasi","f363");
		s.display();
	}
}