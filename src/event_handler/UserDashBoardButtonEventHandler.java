package event_handler;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import pages.BookAppointment;
import pages.UserDashBoard;
public class UserDashBoardButtonEventHandler implements ActionListener {
	private UserDashBoard _dashBoard;
	public UserDashBoardButtonEventHandler(UserDashBoard dashBoard) {
		this._dashBoard=dashBoard;
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		System.out.println("Take Appointment button clicked from User DashBoard");
		BookAppointment obj=new BookAppointment(this._dashBoard);
	}
}
