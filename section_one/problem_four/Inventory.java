package section_one.problem_four;

import java.util.ArrayList;

public class Inventory {

	ArrayList<Product> products = new ArrayList<>();

	public void addProduct(Product p) {
		products.add(p);
	}

	public void removeProduct(int id) {
		products.remove(id);
	}

	public void updateProduct(int id, double newPrice, int newQuantity) {
		for (Product pro : products) {
			if (pro.getId() == id) {
				pro.setPrice(newPrice);
				pro.setQuantity(newQuantity);
				System.out.println("Products updated successfully");
				return;
			}
		}
	}

	public void displayAllProducts() {
		for (Product pro : products) {
			pro.displayProducts();
		}
	}

}
