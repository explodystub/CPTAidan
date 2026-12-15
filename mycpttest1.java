import arc.*;

public class mycpttest1{
	public static void main(String[] args){
		Console con = new Console("CPT Test");
		con.println("Hello World");
		con.fillOval(100, 100, 50, 50);
		String name;
		con.println("What is your name?");
		name = con.readLine();
		con.println("Your name is "+name);
	}
}
