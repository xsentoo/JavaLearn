package com.hospitalManagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Hospitalmanagement {

	private static final String url = "jdbc:mysql://localhost:8889/hospitalm";
	private static final String username="root";
	private static String password="root";
	
	public static void main (String[]args) {
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		}catch(Exception e) {
			
		}
		
	
	Scanner scn = new Scanner(System.in);
	try {
		Connection connection = DriverManager.getConnection(url,username,password);
		System.out.println("Connected db");
		Patient patient = new Patient(connection,scn);
		Doctor doctor = new Doctor(connection);
		while(true) {
			System.out.println("Bienvenue Isma Hospital");
			System.out.println("1.Add patient");
			System.out.println("2.View patient");
			System.out.println("3.View doctors");
			System.out.println("4.Book appointments");
			System.out.println("5.Exit");
			
			System.out.println("Enter your choice ");
			int choice = scn.nextInt();
			
			switch(choice) {
			case 1:patient.addPatient();
			break;
			case 2 : patient.viewpatient();
			break;
			case 3 : doctor.viewDoctor();
			break;
			case 4 : bookappointment(patient, doctor,connection,scn);
			
			break;
			case 5:return;
			
			default:System.out.println("Invalid request ");
			break;
			}
		}
		
	}
	catch(Exception e) {
		e.printStackTrace();
	}
}

public static void bookappointment(Patient patient,Doctor doctor,Connection connection,Scanner scn) {
	System.out.println("Enter the patient Id : ");
	int patientId = scn.nextInt();
	
	System.out.println("Enter the patient Name");
	String patientname=scn.next();
	

	System.out.println("Enter the Doctor Id : ");
	int doctorid=scn.nextInt();
	

	System.out.println("Enter the apointment Date ");
	String appoimentdate=scn.next();
	
	if (patient.getPatientId(patientId)&&doctor.getdoctorid(doctorid)) {
		if (checkdoctoravailablity(doctorid,appoimentdate,connection)) {
			
			String appointmentquery = "INSERT INTO APPOITMENTS(patient_id, doctor_id, apointment_date) VALUES (?,?,?)";
			try {
				PreparedStatement p = connection.prepareStatement(appointmentquery);
				p.setInt(1, patientId);
				p.setInt(2, doctorid);
				p.setString(3, appoimentdate);				int rowsaffected=p.executeUpdate();
				if(rowsaffected>0) {
					System.out.println("Appointment booked");
					
				}else {
					System.out.println("Failed to book ");
				}
			}catch(Exception e) {
				
			}
		}
		
		
	}
	
	
	
}

private static boolean checkdoctoravailablity(int doctorid, String appoimentdate, Connection connection) {
    try {
        String query = "SELECT COUNT(*) FROM APPOITMENTS WHERE doctor_id=? AND apointment_date=?";

        PreparedStatement p = connection.prepareStatement(query);
        p.setInt(1, doctorid);
        p.setString(2, appoimentdate);
        ResultSet r = p.executeQuery();

        if (r.next()) {
            return r.getInt(1) == 0;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}}
