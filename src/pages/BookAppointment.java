package pages;

import java.awt.FlowLayout;

import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import database_part.DepartmentDoctorSave;
import event_handler.DepartmentSelectEventHandler;
import event_handler.DepartmentSubmitEventHandler;
import ui_event_handler.BookAppointmentSymptom;

public class BookAppointment extends JFrame{
	JLabel department, doctor,symptom;
	JTextField symptomTxt;
	JButton submit;
	String[] departmentArray= {"Orthopedics","Cardiology","Obstetrics & Gynecology","Neurology","ENT","Oncology","Pediatrics"};
	public JComboBox<String>departmentSelect;
	public JComboBox<String>doctorSelect;
	public JTextArea symptomArea;
	
	public BookAppointment(UserDashBoard dashboard) {
		setTitle("Appointment Booking Page");
		setSize(900,750);
		setLocation(300,40);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BoxLayout(getContentPane(),BoxLayout.Y_AXIS));
		//Department DropDown
		JPanel p1=new JPanel(new FlowLayout(FlowLayout.CENTER));
		department=new JLabel("Department : ");
		p1.add(department);
		departmentSelect=new JComboBox<>(departmentArray);
		p1.add(departmentSelect);
		add(p1);
		//Doctor DropDown
		JPanel p2=new JPanel(new FlowLayout(FlowLayout.CENTER));
		doctor=new JLabel("Choose Doctor : ");
		p2.add(doctor);
		doctorSelect=new JComboBox<>();
		p2.add(doctorSelect);
		add(p2);
		//adding Action Listener to DepartmentSelect comboBox
		DepartmentSelectEventHandler handler=new DepartmentSelectEventHandler(this);
		departmentSelect.addActionListener(handler);
		//Message box
		JPanel p3=new JPanel(new FlowLayout(FlowLayout.CENTER));
		symptom=new JLabel("Write about Symptoms and Condition of your disease:");
		p3.add(symptom);
	    symptomArea=new JTextArea(10,30);
	    symptomArea.setLineWrap(true);
	    BookAppointmentSymptom b1=new BookAppointmentSymptom();
	    symptomArea.addKeyListener(b1);
	    JScrollPane scrollPane=new JScrollPane(symptomArea);
	    p3. add(scrollPane);
	    add(p3);
	    //Submit button
	    JPanel p4=new JPanel(new FlowLayout(FlowLayout.CENTER));
	    submit=new JButton("Submit");
	    p4.add(submit);
	    add(p4);
	    
	    //ADDING action listener
	    DepartmentSubmitEventHandler handler2=new DepartmentSubmitEventHandler(this,dashboard);
	    submit.addActionListener(handler2);
		setVisible(true);
		}
	
		public JComboBox<String> getDepartmentSelect() {
		return departmentSelect; //returning the ComboBox String array
		}
		public JComboBox<String> getDoctorSelect(){
	    return doctorSelect;   //returning the ComboBox String array
		}	
}
