package section_one.problem_one;

public class Main {

	public static void main(String[] args) {
		OnlineOrder amazon = new OnlineOrder(1, "9-12-2026", 2500, "wardha");
		amazon.displayDetails();

		OnlineOrder filpkart = new OnlineOrder(2, "9-12-2026", 3500, "pune");
		filpkart.displayDetails();

	}
}
