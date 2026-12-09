package section_two.problem_one;

public class Second {

	public static int findingFirstDuplicate(int[] arr) {
		boolean[] visited = new boolean[arr.length];

		for (int i = 0; i < arr.length; i++) {

			if (visited[i]) {
				continue;
			}

			int count = 1;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
				}
			}

			if (count > 1) {
				return arr[i];
			}
		}

		return -1;
	}

	public static void main(String[] args) {
		int[] arr = { 11, 22, 33, 44, 55, 33, 22, 11, 22 };
		int ans = findingFirstDuplicate(arr);
		System.out.println(ans);
	}
}
