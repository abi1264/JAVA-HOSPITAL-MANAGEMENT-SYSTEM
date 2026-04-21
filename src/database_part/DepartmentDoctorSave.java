package database_part;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

public class DepartmentDoctorSave {
	Connection connection;
	public void MakeConnection(DataBase_Connection conn) throws SQLException{
		connection=conn.getConnection();
	}
	public void insertInfo(String userEmail,String department,String doctor, String symptom) throws SQLException{
		LocalDateTime createdDateTime=LocalDateTime.now();
		Timestamp timestamp=Timestamp.valueOf(createdDateTime);
		String sql="INSERT INTO appointment(created_at,user_email,department,doctor,symptom)VALUES(?,?,?,?,?)";
		PreparedStatement ps=connection.prepareStatement(sql);
		ps.setTimestamp(1,timestamp);
		ps.setString(2,userEmail);
		ps.setString(3,department);
		ps.setString(4,doctor);
		ps.setString(5,symptom);
		ps.executeUpdate();
		System.out.println("Successfully booked an appointment ! ");
	}
}
