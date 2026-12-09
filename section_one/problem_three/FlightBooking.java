package section_one.problem_three;

public class FlightBooking implements Booking{

	@Override
	public void bookTicket() {
		System.out.println("Flight Ticket Booked Successfully");
	}

	@Override
	public void displayBookingDetails() {
		System.out.println("Booking type : Flight");
	}

	
}
