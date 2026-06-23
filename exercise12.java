package Day3;

public class exercise12 {

	public static void main(String[] args) {
		StringBuffer username=new StringBuffer("JavaUser");
username.append("123");
System.out.println(" Add \"123\" at the end of the username:"+username);
username.insert(4,"Pro");
System.out.println("Add \"Pro\" after the word \"Java\": "+username);
StringBuffer str=new StringBuffer("JavaProUser123");
int start=username.indexOf("User");

username.replace(start,start+4,"Developer");
System.out.println(" Change \"User\" into \"Developer\":"+username);
username.delete(username.length()-3,username.length());
System.out.println(" Remove the last three characters: "+username);

System.out.println(" Reverse the final value : "+username.reverse());

System.out.println("Find the number of characters: "+username.length());
System.out.println("Find the current storage capacity :"+username.capacity());
System.out.println("Display the character available at index 2: "+username.charAt(2));
username.setCharAt(0,'X');
System.out.println("Display the character available at index 2 :"+username);
String result=username.toString();
System.out.println("Convert the StringBuffer value into String :"+result);
	
	}

}
