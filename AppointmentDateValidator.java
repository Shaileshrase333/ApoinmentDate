package ExceptionHandling16July.AppoinmentDate;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class AppointmentDateValidator {
    public static void main(String[] args) throws InvalidDateFormatException, PastDateException {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter appointment date (dd-MM-yyyy): ");
            String input = sc.nextLine();


            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            sdf.setLenient(false); // strict format check


            Date appointmentDate = sdf.parse(input);


            Date today = sdf.parse(sdf.format(new Date()));


            if (appointmentDate.before(today)) {
                throw new PastDateException("Date cannot be in the past.");
            }

            System.out.println("Appointment date is valid!");

        } catch (ParseException e) {

            System.out.println("Error: Invalid date format. Use dd-MM-yyyy.");
        } finally {
            System.out.println("Date validation complete.");
        }

        sc.close();
    }
}