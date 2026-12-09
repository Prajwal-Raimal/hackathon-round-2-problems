
package section_two.problem_one;

import java.util.Arrays;

public class Four {

	public static String checkAnagram(String str1, String str2) {

		String result = " ";

		if (str1.length() != str2.length()) {
			result = "Both Strings are not an Anagram Strings";
			return result;
		}

		char[] arr1 = str1.toCharArray();
		char[] arr2 = str2.toCharArray();

		Arrays.sort(arr1);
		Arrays.sort(arr2);

		for (int i = 0; i < arr1.length; i++) {

			if (arr1[i] != arr2[i]) {
				result = "Both Strings are not an Anagram Strings";
				return result;
			}
		}

		result = "Both Strings are Anagram Strings";
		return result;
	}

	public static void main(String[] args) {

		String str1 = "listen";
		String str2 = "silent";

		String result = checkAnagram(str1, str2);

		System.out.println(result);
	}
}
