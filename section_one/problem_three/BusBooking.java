package section_one.problem_three;

public class BusBooking implements Booking {

	@Override
	public void bookTicket() {
		System.out.println("Bus Ticket booked successfully");
	}

	@Override
	public void displayBookingDetails() {
		System.out.println("Booking type : bus");
	}

}
