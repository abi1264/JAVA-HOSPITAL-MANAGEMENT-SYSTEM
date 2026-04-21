package logic;

import java.util.HashMap;
import java.util.Map;
public class MapDoctorDepartment {
	public Map<String,String[]> getDoctorMap(){
		Map<String,String[]> doctorMapping=new HashMap<>();
		doctorMapping.put("Orthopedics",new String[]{"Dr.Suraj Thapa Magar","Dr.Shrawn Dhaubandel"});
		doctorMapping.put("Cardiology",new String[] {"Dr.Ravi Kumar Sha","Dr.Manish Khanal"});
		doctorMapping.put("Obstetrics & Gynecology", new String[]{"Dr.Nikesh Kc","Dr.Kailsh Joshi"});
		doctorMapping.put("Neurology", new String[] {"Dr.Abishek Thapa","Dr.Hari Bhatta"});
		doctorMapping.put("ENT", new String[] {"Dr.Pankaj Mahato","Dr.Puja Mahato"});
		doctorMapping.put("Oncology", new String[] {"Dr.Madan Nath","Dr.Bishwa Prasad yadav"});
		doctorMapping.put("Pediatrics", new String[] {"Dr.Upendra Shah","Dr.Ujjima Shrestha"});
		return doctorMapping;
		//returning to the DepartmentSelectEvenetHandler
		}
	}


