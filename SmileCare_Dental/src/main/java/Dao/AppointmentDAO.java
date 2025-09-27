package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


import connection.DBConnection;
import model.Appointment;

public class AppointmentDAO {

	public static void insert(Appointment ap) {

		try {

			Connection conn = DBConnection.createConnection();
			String sql = " Insert into appointments (patientName,serviceType,dateTime,cost) values(?,?,?,?)";
			PreparedStatement pst = conn.prepareStatement(sql);

			pst.setString(1, ap.getPatientName());
			pst.setString(2, ap.getServiceType());
			pst.setString(3, ap.getDateTime());
			pst.setInt(4, ap.getCost());

			pst.executeUpdate();

		} catch (Exception e) {

			e.printStackTrace();
		}

	}

	public static List<Appointment> getall() {

		List<Appointment> list = new ArrayList<Appointment>();

		try {

			Connection conn = DBConnection.createConnection();
			String sql = " Select * from appointments";
			PreparedStatement pst = conn.prepareStatement(sql);
			ResultSet rs = pst.executeQuery();
			while(rs.next()) {

				Appointment ap = new Appointment();
				ap.setId(rs.getInt("id"));
				ap.setPatientName(rs.getString("patientName"));
				ap.setServiceType(rs.getString("serviceType"));
				ap.setDateTime(rs.getString("dateTime"));
				ap.setCost(rs.getInt("cost"));
				list.add(ap);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public static boolean isSlotBooked(String dateTime) {

		boolean flag = false;

		try {
			Connection conn = DBConnection.createConnection();
			String sql = " Select * from appointments where dateTime=?";
			PreparedStatement pst = conn.prepareStatement(sql);
			pst.setString(1, dateTime);
			ResultSet rs = pst.executeQuery();
			if (rs.next()) {

				flag = true;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;

	}

}
