package database_part;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JFrame;

import database_part.AppointmentHistory;
import database_part.DataBase_Connection;

public class DeleteAppointmentPage  {
	Connection conn;
	String _email;
	AppointmentHistory page;
	public DeleteAppointmentPage(AppointmentHistory page,DataBase_Connection db,String email) throws SQLException {
		_email=email;
		System.out.println("The email is : "+ _email);
		try {
			conn=db.getConnection();
			String sql = "DELETE FROM appointment WHERE id = ("
		               + "SELECT * FROM (SELECT MAX(id) FROM appointment WHERE user_email = ?) AS temp)";
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setString(1,_email);
			int rows=ps.executeUpdate();
			if(rows>0) {
				System.out.println("Appointment deleted successfully");
			}
			else {
				System.out.println("No appointments found");
			}	
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		AppointmentHistory redirectPage=new AppointmentHistory(db,_email);
	}
}