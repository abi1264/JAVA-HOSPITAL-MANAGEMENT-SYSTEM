package event_handler;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

import logic.MapDoctorDepartment;
import pages.BookAppointment;

public class DepartmentSelectEventHandler implements ActionListener {
	private BookAppointment page;
	private Map<String,String[]>doctorMap;
	public DepartmentSelectEventHandler(BookAppointment page) {
		this.page=page;
	//Load map once
	MapDoctorDepartment obj=new MapDoctorDepartment();
	doctorMap=obj.getDoctorMap();  //Mapping class bata sabai maps leyera yo reference variable ma save garyo
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		System.out.println("Department Dropdown action listener called");
		//get Selected department from page
		String selectedDept=(String) page.getDepartmentSelect().getSelectedItem();
		//clear old doctor
		page.getDoctorSelect().removeAllItems();
		//Get doctors list
		String[] doctorList=doctorMap.get(selectedDept);
		if(doctorList!=null) {
			for (String doc:doctorList) {
				page.getDoctorSelect().addItem(doc);
			}
		}
	}
}
