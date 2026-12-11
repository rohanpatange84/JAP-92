public class App03{

	public static void f1(int n){
		if(n<1) return;
		n--;
		System.out.println("Rohan");
		f1(n);
	}

	public static void main(String[] args) {
		int n=4;
		f1(4);
	}
}