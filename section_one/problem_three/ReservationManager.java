package section_one.problem_three;

public class ReservationManager implements ReservationManagement{

	@Override
	public void viewReservation() {
		System.out.println("Reservation details displayed");
	}

	@Override
	public void cancelReservation() {
		System.out.println("Reservation cancelled successfully");
	}

}
