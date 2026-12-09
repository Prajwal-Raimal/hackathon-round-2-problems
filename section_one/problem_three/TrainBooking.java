package section_one.problem_three;

public class TrainBooking implements Booking {

	@Override
	public void bookTicket() {
		System.out.println("Train Ticket Booked successfully");
	}

	@Override
	public void displayBookingDetails() {
		System.out.println("Booking Type : Train");
	}

}
