package event_handler;
import java.awt.event.ActionEvent;

import database_part.DeleteAppointmentPage;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import database_part.AppointmentHistory;
import database_part.DataBase_Connection;
public class DeleteAppointmentHandler implements ActionListener {
	private DataBase_Connection db;
	private AppointmentHistory appointmentPage;
	String _email;
		public DeleteAppointmentHandler(AppointmentHistory appointmentPage,DataBase_Connection db,String email) {
			this.appointmentPage=appointmentPage;
			this.db=db;
			this._email=email;
		} 
	  @Override
		public void actionPerformed(ActionEvent e) {
			System.out.println("Delete my latest appointment clicked");
			//redirect to next page
			try {
				DeleteAppointmentPage page =new DeleteAppointmentPage(appointmentPage,db,_email);
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}	
		}
	}


