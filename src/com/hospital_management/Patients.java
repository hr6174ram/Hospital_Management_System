package com.hospital_management;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
/*
select query - executeQuery();
insert query - executeUpdate();
 */

public class Patients {
    private Connection connection; //to connect the java and sql
    private Scanner scn; // to get input from users

    //Constructor
    public  Patients(Connection connection , Scanner scn)
    {
        this.connection = connection;
        this.scn = scn;
    }

    // TO add the patient
    public void addPatient()
    {
        //logic
        System.out.println("Enter the Patient Name : ");
        String Name = scn.next();
        System.out.println("Enter the Patient Age : ");
        int Age = scn.nextInt();
        System.out.println("Enter the Patient Gender : ");
        String Gender = scn.next();

        // Queries for insert patient details
        try {
            String query = "INSERT INTO patients(name,age,gender) VALUES(?,?,?)";
            /*
            Prepare statement :
            A PreparedStatement in JDBC is a precompiled SQL statement that allows parameters to be set dynamically using placeholders (?) and is used to execute queries securely and efficiently.
             */
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, Name);
            ps.setInt(2, Age);
            ps.setString(3, Gender);
            // if any records is affected that means patient is added then pop a message to developer.
            int affectedrows = ps.executeUpdate(); //to execute SQL queries in the database.
            if (affectedrows > 0) {
                System.out.println("Patient Added");
            } else {
                System.out.println("Patient inserted failed");
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    // to view the patients
    public void viewpatient()
    {
        String query = "SELECT * from patients";
        try
        {
            PreparedStatement ps = connection.prepareStatement(query);
            /*
            ResultSet is an object in JDBC that stores the data returned from a SELECT query. When you use executeQuery(), it returns a ResultSet.
             */
            /*
            executeQuery() is a method used to execute SQL SELECT statements in Java.It is used only for retrieving data from the database.It returns a ResultSet object.
             */
            ResultSet r = ps.executeQuery();
            System.out.println("Patients");
            System.out.println("-------*********---------");
            System.out.println("|patient id | Name | Age | Gender |");
            while(r.next())
            {
                int id = r.getInt("id");
                String name = r.getString("name");
                int age = r.getInt("age");
                String gender = r.getString("gender");
                System.out.printf("|%-12s|%-8s|%-8s|%-10s|\n",id,name,age,gender);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
    public boolean getPatientId(int id)
    {
        String query = "SELECT * FROM patients where id = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet r = ps.executeQuery();
            if (r.next()) {
                return true;
            } else {
                return false;
            }
        }
        catch (Exception E)
        {
            E.printStackTrace();
        }
        return false;
    }
}
