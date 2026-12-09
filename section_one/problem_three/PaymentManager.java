package section_one.problem_three;

public class PaymentManager implements Payment {

	@Override
	public void makePayment(double amount) {
		System.out.println("payment successfully " + amount);
	}

	@Override
	public void refundPayment(double amount) {
		System.out.println("Refund successfully " + amount);
	}

	
}
