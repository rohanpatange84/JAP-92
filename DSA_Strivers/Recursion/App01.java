
//this is the infinite Recursion their is no base condition, stack overflaw occurs after memory full

public class App01{

	public static void f1(){
		System.out.println("Hello");
		f1();
	}

	public static void main(String[] args) {
		f1();
	}
}