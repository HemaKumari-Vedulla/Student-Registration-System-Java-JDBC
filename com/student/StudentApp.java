package com.student;
import java.sql.*;
import java.util.Scanner;
public class StudentApp {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        while(true)
        {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Exit");
            System.out.println("Choose Option : ");
            int choice = sc.nextInt();
            if(choice==1)
            {
                addStudent(sc);
            }
            else if(choice==2)
            {
                viewStudents();
            }
            else
            {
                System.out.println("Thank You!");
                break;
            }
        }
        sc.close();
    }
    static void addStudent(Scanner sc)
    {
        try
        {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("Insert into students values (?,?,?,?)");
            System.out.print("ID: ");
            ps.setInt(1,sc.nextInt());
            sc.nextLine();

            System.out.print("Name: ");
            ps.setString(2,sc.nextLine());

            System.out.print("Department: ");
            ps.setString(3,sc.nextLine());

            System.out.print("Email: ");
            ps.setString(4,sc.nextLine());

            ps.executeUpdate();
            System.out.println("Student added successfully!...");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    static void viewStudents()
    {
        try
        {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("Select * from students");

            System.out.println("\n--- Student List ---");
            while(rs.next())
            {
                System.out.println(
                    rs.getInt(1)+" | " +
                    rs.getString(2) + " | " +
                    rs.getString(3) + " | " +
                    rs.getString(4)
                );
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
