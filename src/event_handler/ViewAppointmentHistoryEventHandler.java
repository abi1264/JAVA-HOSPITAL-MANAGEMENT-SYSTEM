package event_handler;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import database_part.AppointmentHistory;
import database_part.DataBase_Connection;
import pages.UserDashBoard;

public class ViewAppointmentHistoryEventHandler implements ActionListener {
	private String _email;
	private DataBase_Connection _db;
	public ViewAppointmentHistoryEventHandler(DataBase_Connection db,String email) {
		_db=db;
		_email=email;
		System.out.println("Email is : "+_email);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		System.out.println("View Appointment History Button is clicked");
		try {
			AppointmentHistory history=new AppointmentHistory(_db,_email);
		} catch (SQLException e1) {
			
			e1.printStackTrace();
		}
	}
}
