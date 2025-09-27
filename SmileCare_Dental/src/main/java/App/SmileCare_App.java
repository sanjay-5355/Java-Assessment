package App;

import java.util.List; 
import java.util.Scanner;

import Dao.AppointmentDAO;
import model.Appointment;

public class SmileCare_App {

	public static int getEstimatedCost(String serviceType) {
		switch (serviceType.toLowerCase()) {
		case "cleaning":
			return 500;
		case "filling":
			return 1500;
		case "root canal":
			return 5000;
		default:
			return 0;
		}
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		AppointmentDAO dao = new AppointmentDAO();

		while (true) {

			System.out.println("=== SmileCare Dental Services ===");
			System.out.println("1. Book Appointment");
			System.out.println("2. View All Appointments");
			System.out.println("3. Exit");
			System.out.print("Enter choice: 1-3 ");

			int choice = sc.nextInt();
			sc.nextLine();

			try {

				if (choice == 1) {

					System.out.println("Patient name:");
					String name = sc.nextLine();

					System.out.println("Service (cleaning, filling, root canal) :");
					String service = sc.nextLine();

					int cost = getEstimatedCost(service);
					if (cost == 0) {
						System.out.println("Invalid service selected! Please try again.");
						continue;
					}

					System.out.println("Enter Appoitment date (YY-MM-DD) : ");
					String date = sc.nextLine();

					boolean flag = AppointmentDAO.isSlotBooked(date);

					if (flag == true) {

						System.out.println("Sorry!!!, this slot is already booked. Please choose another.");
						continue;
					} else {

						System.out.println(name + "!  Your appointment booked successfully on :" + date);
						System.out.println("Estimated Cost->" + cost);
						
						Appointment ap = new Appointment();
				        ap.setPatientName(name);
				        ap.setServiceType(service);
				        ap.setDateTime(date);   
				        ap.setCost(cost);

				        
				        AppointmentDAO.insert(ap);
					}

				} else if (choice == 2) {

					List<Appointment> list = AppointmentDAO.getall();

					for (Appointment ap : list) {
						System.out.println(ap);

					}

				} else if (choice == 3) {

					System.out.println("GOOD BYE:)");
					break;
				} else {

					System.out.println("Invalid choice :( ");
				}

			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}
}
