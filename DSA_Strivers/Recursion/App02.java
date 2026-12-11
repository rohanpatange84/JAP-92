public class App02{

	public static void f1(int cnt){
		
		if(cnt==5) return;
		System.out.println(cnt);
		cnt++;
		f1(cnt);

	}

	public static void main(String[] args) {
		int cnt=0;
		f1(cnt);

	}
}