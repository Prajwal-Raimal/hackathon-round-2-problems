package section_one.problem_four;

public class Main {

	public static void main(String[] args) {
		Inventory inventory = new Inventory();

		Product p1 = new Product(1, "Samsung", "Electronics", 15000, 10);
		Product p2 = new Product(2, "Hp Laptop", "Electronics", 50000, 5);
		Product p3 = new Product(3, "Headphones", "Accessories", 400, 100);
		Product p4 = new Product(4, "Keyboard", "Accessoreis", 1000, 10);

		inventory.addProduct(p1);
		inventory.addProduct(p2);
		inventory.addProduct(p3);
		inventory.addProduct(p4);

		inventory.displayAllProducts();

	}
}
