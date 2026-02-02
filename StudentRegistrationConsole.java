import java.io.FileWriter;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.regex.Pattern;

public class StudentRegistrationConsole {
    private static int counter = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Student Registration ===");

            System.out.print("First Name: ");
            String fname = sc.nextLine().trim();

            System.out.print("Last Name: ");
            String lname = sc.nextLine().trim();

            System.out.print("Email: ");
            String email = sc.nextLine().trim();

            System.out.print("Confirm Email: ");
            String cemail = sc.nextLine().trim();

            if (!email.equals(cemail)) {
                System.out.println("❌ Emails do not match!");
                continue;
            }

            System.out.print("Password (8-20 chars, letters + digits): ");
            String pass = sc.nextLine().trim();

            System.out.print("Confirm Password: ");
            String cpass = sc.nextLine().trim();

            if (!pass.equals(cpass)) {
                System.out.println("❌ Passwords do not match!");
                continue;
            }

            if (!Pattern.matches("^(?=.*[A-Za-z])(?=.*\\d).{8,20}$", pass)) {
                System.out.println("❌ Weak password! Must contain letters & digits, 8-20 chars.");
                continue;
            }

            System.out.print("Gender (Male/Female): ");
            String gender = sc.nextLine().trim();
            if (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female")) {
                System.out.println("❌ Invalid gender!");
                continue;
            }

            System.out.print("Department (Civil, CSE, Electrical, E&C, Mechanical): ");
            String dept = sc.nextLine().trim();
            if (!(dept.equalsIgnoreCase("Civil") || dept.equalsIgnoreCase("CSE") ||
                  dept.equalsIgnoreCase("Electrical") || dept.equalsIgnoreCase("E&C") ||
                  dept.equalsIgnoreCase("Mechanical"))) {
                System.out.println("❌ Invalid department!");
                continue;
            }

            System.out.print("Date of Birth - Year (1965-2010): ");
            int year = sc.nextInt();
            System.out.print("Month (1-12): ");
            int month = sc.nextInt();
            System.out.print("Day (1-31): ");
            int day = sc.nextInt();
            sc.nextLine(); // consume newline

            if (year < 1965 || year > 2010 || month < 1 || month > 12 || day < 1 || day > 31) {
                System.out.println("❌ Invalid DOB!");
                continue;
            }

            LocalDate dob = LocalDate.of(year, month, day);

            String id = LocalDate.now().getYear() + "-" + String.format("%05d", counter++);
            String record = id + " | " + fname + " " + lname + " | " + gender + " | " + dept + " | " + dob;

            System.out.println("✅ Registered: " + record);

            // Save to file
            try (FileWriter fw = new FileWriter("students.txt", true)) {
                fw.write(record + "\n");
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            System.out.print("Register another student? (yes/no): ");
            String ans = sc.nextLine().trim();
            if (!ans.equalsIgnoreCase("yes")) break;
        }

        System.out.println("Exiting Student Registration.");
        sc.close();
    }
}
