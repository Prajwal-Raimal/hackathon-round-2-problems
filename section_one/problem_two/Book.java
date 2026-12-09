package section_one.problem_two;

import java.util.ArrayList;

public class Book implements Library {

	ArrayList<String> book = new ArrayList<>();

	@Override
	public void addElement(String element) {
		book.add(element);
		System.out.println(element + "Added successfully");
	}

	@Override
	public void searchElement() {
		for (String str : book) {
			System.out.println(str);
		}

	}

	@Override
	public void removeElement(String element) {
		book.remove(element);
		System.out.println(element + "Remove successfully");
	}

}
