package event_handler;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import database_part.AppointmentHistory;
import database_part.DataBase_Connection;
import database_part.DepartmentDoctorSave;
import pages.BookAppointment;
import pages.UserDashBoard;

public class DepartmentSubmitEventHandler implements ActionListener {
	private BookAppointment _page;
	private UserDashBoard _dashBoard;
	public DepartmentSubmitEventHandler(BookAppointment page, UserDashBoard dashBoard) {
		_page=page;
		_dashBoard=dashBoard;	
	}
	public void actionPerformed(ActionEvent e) {
		System.out.println("Submit button clicked of department selection page");
		//collect data from the that page
		String department=(String) _page.getDepartmentSelect().getSelectedItem();
		String doctor=(String) _page.getDoctorSelect().getSelectedItem();
		String symptoms=_page.symptomArea.getText();
		String email=_dashBoard.e_mail;
		try {
			DataBase_Connection db=new DataBase_Connection();
			DepartmentDoctorSave appointment=new DepartmentDoctorSave();
			appointment.MakeConnection(db);
			appointment.insertInfo(
					email,
					department,
					doctor,
					symptoms
					);
			//hide the current page
			_page.setVisible(false);
			//Redirecting to the User DashBoard
		_dashBoard.setVisible(true);
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
	}
}
