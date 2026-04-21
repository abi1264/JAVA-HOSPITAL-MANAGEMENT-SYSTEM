package database_part;
import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import database_part.AppointmentHistory;
import database_part.DataBase_Connection;
import pages.UpdateForm;

public class UpdateAppointmentPage {
    Connection conn;
    String _email;
    AppointmentHistory page;
    String dbDate;
    String dbDepartment;
    String dbDoctor;
    String dbSymptom;
    public UpdateAppointmentPage(AppointmentHistory page, DataBase_Connection db, String email) throws SQLException {
        this.page = page;
        this._email = email;
        System.out.println("The email is : " + _email);
        try {
            conn = db.getConnection();
            String sql = "SELECT * FROM appointment WHERE id = ("
                       + "SELECT * FROM (SELECT MAX(id) FROM appointment WHERE user_email = ?) AS temp)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, _email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
            	 dbDate=rs.getString("created_at");
    			 dbDepartment=rs.getString("department");
    			 dbDoctor=rs.getString("doctor");
    			 dbSymptom=rs.getString("symptom"); 
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        //Open the Update form with prefilled data
         UpdateForm page2=new UpdateForm(_email,dbDate,dbDepartment,dbDoctor,dbSymptom);
    }
}