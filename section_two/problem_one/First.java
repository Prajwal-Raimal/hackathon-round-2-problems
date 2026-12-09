package section_two.problem_one;

public class First {

	public static void main(String[] args) {

		System.out.println("Program started..");
		for (int i = 1; i <= 6; i++) {
			if (i == 1) {
				System.out.println("200");
			} else if (i == 2) {
				System.out.println("400 600");
			} else if (i == 3) {
				System.out.println("300");
			} else if (i == 4) {
				System.out.println("600 900 1200");
			} else if (i == 5) {
				System.out.println("400");
			} else {
				System.out.println("800 1200 1600 2000");
			}
		}
	}
}
