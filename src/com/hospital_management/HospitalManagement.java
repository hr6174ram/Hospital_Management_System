package com.hospital_management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class HospitalManagement {
    private static final String url = "jdbc:mysql://localhost:3306/Hospital_Management";
    private static final String username ="root";
    private static final String password ="HariRam@007";

    public static void main(String[] args)
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch (Exception e)
        {

        }
        Scanner scn = new Scanner(System.in);
        try
        {
            Connection connection = DriverManager.getConnection(url,username,password);
            System.out.println("Your Database is connected Successfully");
            Patients patient = new Patients(connection,scn);
            Doctors doctor = new Doctors(connection);
            while(true)
            {
                System.out.println("Welcome to Ram Groups International Hospital");
                System.out.println("1. Add Patient");
                System.out.println("2.View Patients");
                System.out.println("3.View Doctors");
                System.out.println("4.Book Appointment");
                System.out.println("5.Exit");

                System.out.println("Enter your Choice : ");
                int choice = scn.nextInt();
                switch (choice)
                {
                    case 1 : patient.addPatient();
                    break;
                    case 2 : patient.viewpatient();
                    break;
                    case 3 : doctor.viewDoctor();
                    break;
                    case 4 :bookAppointment(patient,doctor,connection,scn);
                    System.out.println();
                    break;
                    case 5: return;
                    default:
                        System.out.println("Invaild request");
                        break;
                }
            }

        }
        catch (Exception e)
        {

        }
    }

    public static void bookAppointment(Patients patients , Doctors doctors , Connection connection , Scanner scn)
    {
        System.out.println("Enter the Patient Id : ");
        int patientId = scn.nextInt();
        System.out.println("Enter the Patient Name : ");
        String patientName = scn.next();
        System.out.println("Enter the Doctor Id : ");
        int doctorId = scn.nextInt();
        System.out.println("Enter the Appointment Date(YYYY-MM-DD) : ");
        String appointmentdate = scn.next();
        if(patients.getPatientId(patientId) && doctors.getdoctorId(doctorId))
        {
            if(checkdoctoravailability(doctorId,appointmentdate,connection))
            {
                String appointmentquery =
                         "INSERT INTO appointments (patient_id,patient_name,doctor_id, appointment_date) VALUES (?, ? , ?, ?)";
                try
                {
                    PreparedStatement p = connection.prepareStatement(appointmentquery);
                    p.setInt(1, patientId);
                    p.setString(2, patientName);
                    p.setInt(3,doctorId);
                    p.setString(4, appointmentdate);

                    int rowsaffected = p.executeUpdate();
                    if(rowsaffected > 0)
                    {
                        System.out.println("Appointment Booked");
                    }
                    else
                    {
                        System.out.println("Appointment Failed");
                    }

                }
                catch (Exception e)
                {
                    e.printStackTrace();
                }
            }
        }
    }

    public static boolean checkdoctoravailability(int doctorid, String appointmentdate, Connection connection)
    {
        String query = "SELECT COUNT(*) from appointments where doctor_id = ? AND appointment_date = ?"; // to check the availability of doctor that date
        try
        {
            PreparedStatement p = connection.prepareStatement(query);
            p.setInt(1, doctorid);
            p.setString(2, appointmentdate);
            ResultSet r = p.executeQuery();
            if (r.next()) {
                int count = r.getInt(1);
                if(count == 0)
                {
                    return true;
                }
                else
                {
                    return false;
                }
            }
        }
        catch (Exception e)
        {

        }
        return  false;
    }



}
