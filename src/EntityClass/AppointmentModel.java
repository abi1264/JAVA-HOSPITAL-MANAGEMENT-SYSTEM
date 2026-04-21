package EntityClass;

public class AppointmentModel {
	public String date;
	public String department;
	public String doctor;
	public String symptom;
	public AppointmentModel(String date,String department,String doctor, String symptom) {
		this.date=date;
		this.department=department;
		this.doctor=doctor;
		this.symptom=symptom;
	}
}
