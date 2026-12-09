package section_one.problem_one;

public class OnlineOrder extends Order {

	private String shippingAddress;

	public OnlineOrder(int orderId, String orderDate, double totalAmount, String shippingAddress) {
		super(orderId, orderDate, totalAmount);
		this.shippingAddress = shippingAddress;
	}

	@Override
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Shipping Address     : " + this.shippingAddress);
	}

	public String getShippingAddress() {
		return shippingAddress;
	}

	public void setShippingAddress(String shippingAddress) {
		this.shippingAddress = shippingAddress;
	}

	@Override
	public String toString() {
		return "OnlineOrder [shippingAddress=" + shippingAddress + "]";
	}

}
