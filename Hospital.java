import java.sql.*;
import java.util.Scanner;

public class Hospital {
    // Database details (make sure DB exists in MySQL)
    static final String DB_URL = "jdbc:mysql://localhost:3306/hospital_management";
    static final String USER = "root";   // change if needed
    static final String PASS = "root";   // change if needed

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Step 1: Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Connect to database
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
            System.out.println("Connected to Database!");

            // Step 3: Menu loop
            while (true) {
                System.out.println("\n=== Hospital Management System ===");
                System.out.println("1. Add Patient");
                System.out.println("2. View Patients");
                System.out.println("3. Add Doctor");
                System.out.println("4. View Doctors");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1:  // Add Patient
                        System.out.print("Enter Patient Name: ");
                        String pname = sc.nextLine();
                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Gender: ");
                        String gender = sc.nextLine();
                        System.out.print("Enter Disease: ");
                        String disease = sc.nextLine();

                        String sql1 = "INSERT INTO patients(name, age, gender, disease) VALUES (?, ?, ?, ?)";
                        PreparedStatement pst1 = conn.prepareStatement(sql1);
                        pst1.setString(1, pname);
                        pst1.setInt(2, age);
                        pst1.setString(3, gender);
                        pst1.setString(4, disease);
                        pst1.executeUpdate();
                        System.out.println(" Patient Added Successfully!");
                        break;

                    case 2:  // View Patients
                        Statement stmt1 = conn.createStatement();
                        ResultSet rs1 = stmt1.executeQuery("SELECT * FROM patients");
                        System.out.println("\n--- Patient List ---");
                        while (rs1.next()) {
                            System.out.println(
                                    rs1.getInt("id") + " | " +
                                    rs1.getString("name") +
                                    " | Age: " + rs1.getInt("age") +
                                    " | " + rs1.getString("gender") +
                                    " | Disease: " + rs1.getString("disease")
                            );
                        }
                        break;

                    case 3:  // Add Doctor
                        System.out.print("Enter Doctor Name: ");
                        String dname = sc.nextLine();
                        System.out.print("Enter Specialization: ");
                        String spec = sc.nextLine();

                        String sql2 = "INSERT INTO doctors(name, specialization) VALUES (?, ?)";
                        PreparedStatement pst2 = conn.prepareStatement(sql2);
                        pst2.setString(1, dname);
                        pst2.setString(2, spec);
                        pst2.executeUpdate();
                        System.out.println(" Doctor Added Successfully!");
                        break;

                    case 4:  // View Doctors
                        Statement stmt2 = conn.createStatement();
                        ResultSet rs2 = stmt2.executeQuery("SELECT * FROM doctors");
                        System.out.println("\n--- Doctor List ---");
                        while (rs2.next()) {
                            System.out.println(
                                    rs2.getInt("id") + " | " +
                                    rs2.getString("name") +
                                    " | Specialization: " + rs2.getString("specialization")
                            );
                        }
                        break;

                    case 5:  // Exit
                        System.out.println(" Exiting...");
                        conn.close();
                        sc.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice, try again!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
