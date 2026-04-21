package event_handler;

import java.awt.event.ActionEvent;
import database_part.DataBase_Connection;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import database_part.AppointmentHistory;
import database_part.UpdateAppointmentPage;

public class EditAppointmentHandler implements ActionListener {
	AppointmentHistory appointmentPage;
	DataBase_Connection db;
	String _email;
	public EditAppointmentHandler(AppointmentHistory appointmentPage, DataBase_Connection db,String email) {
		this.appointmentPage=appointmentPage;
		this.db=db;
		this._email=email;
	}
	public void actionPerformed(ActionEvent e) {
		System.out.println("Edit my latest appointment clicked");
		//redirect to next page
		try {
			UpdateAppointmentPage pagee=new UpdateAppointmentPage(appointmentPage,db,_email);
		} catch (SQLException e1) {
			
			e1.printStackTrace();
		}	
	}
}
