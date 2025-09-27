package model;

public class Appointment {

	private int id;
	private String patientName;
	private String serviceType;
	private String dateTime;
	private int cost;
	
	public Appointment() {}

	public Appointment(String patientName, String serviceType, String dateTime, int cost) {

		this.patientName = patientName;
		this.serviceType = serviceType;
		this.dateTime = dateTime;
		this.cost = cost;

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	public String getDateTime() {
		return dateTime;
	}

	public void setDateTime(String dateTime) {
		this.dateTime = dateTime;
	}

	public int getCost() {
		return cost;
	}

	public void setCost(int cost) {
		this.cost = cost;
	}

	public String toString() {

		return "Appointment [id=" + id + ", patient=" + patientName + ", service=" + serviceType + ", date=" + dateTime
				+ ", cost=" + cost + "]";
	}
}
