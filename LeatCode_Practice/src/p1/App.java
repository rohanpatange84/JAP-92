package p1;

public class App {

	public static boolean buddyStrings(String s, String goal) {

		boolean light = true;

		for (int i = 1; i < s.length()-1; i = i + 1) {
			
			if(s.charAt(i)==goal.charAt(i)) {
				continue;
			}
			
			StringBuilder sb1 = new StringBuilder();
			sb1.append(s.charAt(i));
			sb1.append(s.charAt(i+1));

			sb1.reverse();
			System.out.println(sb1);

			StringBuilder sb2 = new StringBuilder();
			sb2.append(goal.charAt(i));
			sb2.append(goal.charAt(i+1));
			System.out.println(sb1);

			if (sb1 == sb2) {
				light = false;
			}

		}

		return light;

	}

	public static void main(String[] args) {

		System.out.println(buddyStrings("aaaaaaabc", "aaaaaaacb"));

	}

}
