package section_one.problem_three;

public class Main {

	public static void main(String[] args) {

		Booking flight = new FlightBooking();
		Booking train = new TrainBooking();
		Booking bus = new BusBooking();

		flight.bookTicket();
		flight.displayBookingDetails();

		train.bookTicket();
		train.displayBookingDetails();

		bus.bookTicket();
		bus.displayBookingDetails();

		ReservationManagement reservation = new ReservationManager();
		reservation.viewReservation();
		reservation.cancelReservation();

		Payment payment = new PaymentManager();
		payment.makePayment(5000);
		payment.refundPayment(1000);

	}
}
