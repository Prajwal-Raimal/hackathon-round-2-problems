package section_two.problem_one;

public class Three {

	public static int printSum(String str) {
		int sum = 0;
		char[] arr = str.toCharArray();
		for (Character ch : arr) {
			if (ch >= '1' && ch <= '9') {
				int num = ch - '0';
				sum += num;
			}
		}
		return sum;
	}

	public static void main(String[] args) {

		String str = "Hackathon18thMay2024";
		int sum = printSum(str);
		System.out.println(sum);

	}
}
