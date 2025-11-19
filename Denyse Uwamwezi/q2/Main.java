package q2;

import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Flight Booking System (Q2) ===");

        // Collect passenger & booking info from user
        System.out.print("Enter passenger name: ");
        String pname = sc.nextLine().trim();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Enter gender (Male/Female/Other): ");
        String gender = sc.nextLine().trim();

        System.out.print("Enter contact (phone/email): ");
        String contact = sc.nextLine().trim();

        System.out.print("Enter travel class (Economy/Business/First): ");
        String travelClass = sc.nextLine().trim();

        System.out.print("Enter seat number (e.g., 12A): ");
        String seat = sc.nextLine().trim();

        System.out.print("Enter payment method (e.g., Card): ");
        String payMethod = sc.nextLine().trim();

        System.out.print("Enter taxes amount (e.g., 50): ");
        double taxes = Double.parseDouble(sc.nextLine().trim());

        System.out.print("Enter discounts amount (e.g., 0): ");
        double discounts = Double.parseDouble(sc.nextLine().trim());

        try {
            Date now = new Date();
            Ticket ticket = new Ticket(
                1, now, now,
                "City International Airport", "KGL", "Kigali",
                "Skyways", "SW", "contact@skyways.example",
                "SW123", "KGL", "NBO", 300.0,          // baseFare = 300
                "John Captain", "LIC-12345", 5,
                "Alice Steward", "Lead", "Day",
                pname, age, gender, contact,
                now, seat, travelClass,
                now, payMethod, 300.0 + taxes - discounts,   // amountPaid (simple)
                null, now   // ticketNumber null => auto-generate, issueDate = now
            );

            double finalFare = ticket.calculateFare(taxes, discounts);
            System.out.println("\n=== Booking Confirmed ===");
            System.out.println(ticket.generateTicketSummary());
            System.out.printf("Base fare: %.2f  Taxes: %.2f  Discounts: %.2f  Final fare: %.2f\n",
                              ticket.getBaseFare(), taxes, discounts, finalFare);
            System.out.println("Payment method: " + ticket.getPaymentMethod());
            System.out.println("Amount paid: " + ticket.getAmountPaid());
        } catch (Exception ex) {
            System.out.println("Error creating booking: " + ex.getMessage());
            ex.printStackTrace();
        } finally {
            sc.close();
        }
    }
}