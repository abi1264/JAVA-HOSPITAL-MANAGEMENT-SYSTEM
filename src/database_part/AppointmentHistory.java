package database_part;
import java.awt.event.ActionListener;
import event_handler.AppointmentHandler;
import java.sql.Connection;
import EntityClass.AppointmentModel;
import event_handler.EditAppointmentHandler;
import pages.LoginPage;
import event_handler.DeleteAppointmentHandler;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class AppointmentHistory extends JFrame {
	Connection conn;
	String _email;
	EditAppointmentHandler handler;
	DeleteAppointmentHandler handler2;
	//List to return list of appointment object records
	List<AppointmentModel>appointments=new ArrayList<>();
	JMenuBar bar1;
	JMenu menu1;	
	JMenuItem item1,item2;
	JPanel p1,p2,p3,titlePanel;
	JLabel deptName,doctorName,symptomText,titleText;
	
	public AppointmentHistory(DataBase_Connection db,String email) throws SQLException {
		System.out.println("Constructor started");
		conn=db.getConnection();
		_email=email;
		setSize(900, 750);
		setLocation(300,40);
		setLayout(null);
		bar1=new JMenuBar();
		menu1=new JMenu("File"); //Menu
		item1=new JMenuItem("New");//MenuItem
		item2=new JMenuItem("Close");
		menu1.add(item1);
		menu1.add(item2);
		bar1.add(menu1);
		setJMenuBar(bar1);
		item1.addActionListener(e -> openFile());
		item2.addActionListener(e->closeFile());
		titlePanel=new JPanel();
		titleText=new JLabel("Your Latest Appointment History details appear below : ");
		titlePanel.add(titleText);
		titlePanel.setBounds(120,20,400,40);
		add(titlePanel);
		getAppointmentHistory();
		displayAppointment();
		JPanel p=new JPanel();
		JButton edit=new JButton("Edit my latest appointment");
		p.add(edit);
		add(p);
		p.setBounds(120,300,200,100);
		//adding action Listener
		handler=new EditAppointmentHandler(this,db,_email);
		edit.addActionListener(handler);
		JPanel p2=new JPanel();
		JButton delete=new JButton("Delete my latest appointment");
		p.add(delete);
		add(p2);
		p2.setBounds(120,300,200,100);
		//adding action Listener
		handler2=new DeleteAppointmentHandler(this,db,_email);
		delete.addActionListener(handler2);
		setVisible(true);
	}
	public void getAppointmentHistory() throws SQLException  {
		String sql="SELECT created_at,department,doctor,symptom FROM appointment WHERE user_email=? ORDER BY created_at DESC";
		PreparedStatement ps=this.conn.prepareStatement(sql);
		ps.setString(1,_email);
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			String dbDate=rs.getString("created_at");
			String dbDepartment=rs.getString("department");
			String dbDoctor=rs.getString("doctor");
			String dbSymptom=rs.getString("symptom");
			AppointmentModel appo=new AppointmentModel(dbDate,dbDepartment,dbDoctor,dbSymptom);
			appointments.add(appo);   // adding the object to the list at one iteration  
		}	
	}
	
	//Display data in table
	public void displayAppointment() {
		String [] Columns= {"Date and Time","Department","Doctor","Symptom"};
		String [][] data=new String[appointments.size()][4];
		int i=0;
		for (AppointmentModel ap:appointments)  //ap is an object of AppointmentModel stored in appointments list
		{
			data[i][0]=ap.date;
			data[i][1]=ap.department;     
			data[i][2]=ap.doctor;
			data[i][3]=ap.symptom;
			i++;	
		}
		JTable table=new JTable(data,Columns);
		//making custom width
		table.getColumnModel().getColumn(0).setPreferredWidth(110); //for date
		table.getColumnModel().getColumn(1).setPreferredWidth(40); //for Department
		table.getColumnModel().getColumn(2).setPreferredWidth(40); //for Doctor
		table.getColumnModel().getColumn(3).setPreferredWidth(400);  //for Symptom
		JScrollPane sp=new JScrollPane(table);
		sp.setBounds(50,100,800,200);
		add(sp);
	}
	public void openFile() {
		System.out.println("openFile is running ");
		new LoginPage();	
	}
	public void closeFile() {
		System.out.println("closeFile is running ");
		this.dispose();
	}	
}