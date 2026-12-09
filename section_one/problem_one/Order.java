package section_one.problem_one;

public class Order {

	private int orderId;
	private String orderDate;
	private double totalAmount;

	public Order(int orderId, String orderDate, double totalAmount) {
		this.orderId = orderId;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
	}

	public void displayDetails() {
		System.out.println("Order ID       : " + orderId);
		System.out.println("Order Date     : " + orderDate);
		System.out.println("total Amount   : " + totalAmount);
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public String getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", orderDate=" + orderDate + ", totalAmount=" + totalAmount + "]";
	}

}
