package section_one.problem_two;

public class Main {

	public static void main(String[] args) {

		Book book = new Book();
		book.addElement("Book");
		book.searchElement();
		book.removeElement("book");

		System.out.println("\n");

		DVD dvd = new DVD();
		dvd.addElement("dvd one");
		dvd.searchElement();
		dvd.removeElement("dvd one");
	}
}
