package section_one.problem_two;

import java.util.ArrayList;

public class DVD implements Library {

	ArrayList<String> dvd = new ArrayList<>();

	@Override
	public void addElement(String element) {
		dvd.add(element);
	}

	@Override
	public void searchElement() {
		for (String str : dvd) {
			System.out.println(str);
		}
	}

	@Override
	public void removeElement(String element) {
		dvd.remove(element);
	}

}
