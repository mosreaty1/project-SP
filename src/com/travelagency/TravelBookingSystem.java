package com.travelagency;

import javax.swing.JOptionPane;
import java.util.Random;

/**
 * Travel Agency Booking System
 * Manages flight searches and bookings using parallel arrays
 */
public class TravelBookingSystem {

    // ===== SET A: FLIGHT DATA (Fixed size: 10 flights) =====
    private static final int MAX_FLIGHTS = 10;
    private static String[] flightIDs = new String[MAX_FLIGHTS];
    private static String[] origins = new String[MAX_FLIGHTS];
    private static String[] destinations = new String[MAX_FLIGHTS];
    private static int[] seatsAvailable = new int[MAX_FLIGHTS];
    private static double[] ticketPrices = new double[MAX_FLIGHTS];
    private static int[] totalSeats = new int[MAX_FLIGHTS]; // To track original seat count

    // ===== SET B: BOOKING DATA (Max capacity: 100 bookings) =====
    private static final int MAX_BOOKINGS = 100;
    private static int[] bookingIDs = new int[MAX_BOOKINGS];
    private static String[] passengerNames = new String[MAX_BOOKINGS];
    private static String[] bookedFlightIDs = new String[MAX_BOOKINGS];

    private static Random random = new Random();

    /**
     * Main method - Entry point of the application
     */
    public static void main(String[] args) {
        // Initialize flight data with sample flights
        initializeFlightData();

        // Show welcome message
        JOptionPane.showMessageDialog(null,
            "Welcome to Travel Agency Booking System!",
            "Welcome",
            JOptionPane.INFORMATION_MESSAGE);

        // Main menu loop
        boolean running = true;
        while (running) {
            String menu = "===== TRAVEL AGENCY SYSTEM =====\n\n" +
                         "1. Search Flights\n" +
                         "2. Book a Flight\n" +
                         "3. View Booking\n" +
                         "4. Cancel Booking\n" +
                         "5. Revenue Report\n" +
                         "6. Exit\n\n" +
                         "Enter your choice:";

            String choice = JOptionPane.showInputDialog(null, menu,
                "Main Menu", JOptionPane.QUESTION_MESSAGE);

            // Handle cancel or close
            if (choice == null) {
                running = false;
                continue;
            }

            // Process user choice
            switch (choice.trim()) {
                case "1":
                    searchFlights();
                    break;
                case "2":
                    bookFlight();
                    break;
                case "3":
                    viewBooking();
                    break;
                case "4":
                    cancelBooking();
                    break;
                case "5":
                    showRevenueReport();
                    break;
                case "6":
                    running = false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null,
                        "Invalid choice! Please enter 1-6.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }

        // Exit message
        JOptionPane.showMessageDialog(null,
            "Thank you for using Travel Agency System!\nGoodbye!",
            "Exit",
            JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Initialize flight data with sample flights
     */
    private static void initializeFlightData() {
        // Flight 1
        flightIDs[0] = "AIU101";
        origins[0] = "Cairo";
        destinations[0] = "Dubai";
        seatsAvailable[0] = 50;
        totalSeats[0] = 50;
        ticketPrices[0] = 250.00;

        // Flight 2
        flightIDs[1] = "EGYPT99";
        origins[1] = "Alexandria";
        destinations[1] = "London";
        seatsAvailable[1] = 30;
        totalSeats[1] = 30;
        ticketPrices[1] = 450.00;

        // Flight 3
        flightIDs[2] = "SKY202";
        origins[2] = "Cairo";
        destinations[2] = "Paris";
        seatsAvailable[2] = 45;
        totalSeats[2] = 45;
        ticketPrices[2] = 400.00;

        // Flight 4
        flightIDs[3] = "AIR303";
        origins[3] = "Luxor";
        destinations[3] = "Rome";
        seatsAvailable[3] = 25;
        totalSeats[3] = 25;
        ticketPrices[3] = 380.00;

        // Flight 5
        flightIDs[4] = "FLY404";
        origins[4] = "Cairo";
        destinations[4] = "New York";
        seatsAvailable[4] = 60;
        totalSeats[4] = 60;
        ticketPrices[4] = 800.00;

        // Flight 6
        flightIDs[5] = "JET505";
        origins[5] = "Dubai";
        destinations[5] = "Cairo";
        seatsAvailable[5] = 40;
        totalSeats[5] = 40;
        ticketPrices[5] = 260.00;

        // Flight 7
        flightIDs[6] = "STAR606";
        origins[6] = "Paris";
        destinations[6] = "Cairo";
        seatsAvailable[6] = 35;
        totalSeats[6] = 35;
        ticketPrices[6] = 420.00;

        // Flight 8
        flightIDs[7] = "WAVE707";
        origins[7] = "London";
        destinations[7] = "Cairo";
        seatsAvailable[7] = 0; // Full flight for testing
        totalSeats[7] = 20;
        ticketPrices[7] = 460.00;

        // Flight 9
        flightIDs[8] = "BLUE808";
        origins[8] = "Sharm El Sheikh";
        destinations[8] = "Berlin";
        seatsAvailable[8] = 28;
        totalSeats[8] = 28;
        ticketPrices[8] = 390.00;

        // Flight 10
        flightIDs[9] = "GOLD909";
        origins[9] = "Hurghada";
        destinations[9] = "Madrid";
        seatsAvailable[9] = 32;
        totalSeats[9] = 32;
        ticketPrices[9] = 410.00;
    }

    /**
     * A. Search Flights - Search by origin and destination
     */
    private static void searchFlights() {
        // Get origin city from user
        String fromCity = JOptionPane.showInputDialog(null,
            "Enter departure city:",
            "Search Flights",
            JOptionPane.QUESTION_MESSAGE);

        if (fromCity == null || fromCity.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                "Search cancelled.",
                "Cancelled",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Get destination city from user
        String toCity = JOptionPane.showInputDialog(null,
            "Enter destination city:",
            "Search Flights",
            JOptionPane.QUESTION_MESSAGE);

        if (toCity == null || toCity.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                "Search cancelled.",
                "Cancelled",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Search for matching flights
        StringBuilder results = new StringBuilder();
        results.append("===== SEARCH RESULTS =====\n\n");
        results.append("From: ").append(fromCity).append("\n");
        results.append("To: ").append(toCity).append("\n\n");

        boolean foundFlights = false;

        // Loop through all flights
        for (int i = 0; i < MAX_FLIGHTS; i++) {
            // String matching using equalsIgnoreCase
            if (origins[i].equalsIgnoreCase(fromCity) &&
                destinations[i].equalsIgnoreCase(toCity) &&
                seatsAvailable[i] > 0) {

                foundFlights = true;
                results.append("Flight ID: ").append(flightIDs[i]).append("\n");
                results.append("Route: ").append(origins[i]).append(" → ")
                       .append(destinations[i]).append("\n");
                results.append("Available Seats: ").append(seatsAvailable[i]).append("\n");
                results.append("Price: $").append(String.format("%.2f", ticketPrices[i]))
                       .append("\n\n");
            }
        }

        if (!foundFlights) {
            results.append("No available flights found for this route.");
        }

        JOptionPane.showMessageDialog(null, results.toString(),
            "Flight Search Results", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * B. Book a Flight - Book a seat on a flight
     */
    private static void bookFlight() {
        // Ask for Flight ID
        String flightID = JOptionPane.showInputDialog(null,
            "Enter Flight ID:",
            "Book Flight",
            JOptionPane.QUESTION_MESSAGE);

        if (flightID == null || flightID.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                "Booking cancelled.",
                "Cancelled",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Find the flight
        int flightIndex = -1;
        for (int i = 0; i < MAX_FLIGHTS; i++) {
            if (flightIDs[i].equalsIgnoreCase(flightID.trim())) {
                flightIndex = i;
                break;
            }
        }

        // Validate flight exists
        if (flightIndex == -1) {
            JOptionPane.showMessageDialog(null,
                "Flight ID not found!",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validate seats available
        if (seatsAvailable[flightIndex] <= 0) {
            JOptionPane.showMessageDialog(null,
                "Sorry, this flight is fully booked!",
                "No Seats Available",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Ask for passenger name
        String passengerName = JOptionPane.showInputDialog(null,
            "Enter Passenger Name:",
            "Book Flight",
            JOptionPane.QUESTION_MESSAGE);

        if (passengerName == null || passengerName.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                "Booking cancelled.",
                "Cancelled",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Find first empty slot in bookings
        int bookingIndex = -1;
        for (int i = 0; i < MAX_BOOKINGS; i++) {
            if (bookingIDs[i] == 0) { // Empty slot
                bookingIndex = i;
                break;
            }
        }

        // Check if booking array is full
        if (bookingIndex == -1) {
            JOptionPane.showMessageDialog(null,
                "Booking system is full! Cannot accept more bookings.",
                "System Full",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Action 1: Decrement seats available
        seatsAvailable[flightIndex]--;

        // Action 2: Create booking
        int ticketID = generateTicketID();
        bookingIDs[bookingIndex] = ticketID;
        passengerNames[bookingIndex] = passengerName.trim();
        bookedFlightIDs[bookingIndex] = flightIDs[flightIndex];

        // Show confirmation
        String confirmation = "===== BOOKING CONFIRMED =====\n\n" +
                            "Ticket ID: " + ticketID + "\n" +
                            "Passenger: " + passengerName + "\n" +
                            "Flight: " + flightIDs[flightIndex] + "\n" +
                            "Route: " + origins[flightIndex] + " → " +
                            destinations[flightIndex] + "\n" +
                            "Price: $" + String.format("%.2f", ticketPrices[flightIndex]) + "\n\n" +
                            "Seats remaining: " + seatsAvailable[flightIndex];

        JOptionPane.showMessageDialog(null, confirmation,
            "Booking Successful", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * C. View Booking - Display booking details
     */
    private static void viewBooking() {
        // Ask for booking ID
        String input = JOptionPane.showInputDialog(null,
            "Enter Booking/Ticket ID:",
            "View Booking",
            JOptionPane.QUESTION_MESSAGE);

        if (input == null || input.trim().isEmpty()) {
            return;
        }

        int ticketID;
        try {
            ticketID = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                "Invalid Ticket ID! Please enter a number.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Search for booking
        int bookingIndex = findBookingIndex(ticketID);

        if (bookingIndex == -1) {
            JOptionPane.showMessageDialog(null,
                "Booking not found!",
                "Not Found",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Find flight details
        String flightID = bookedFlightIDs[bookingIndex];
        int flightIndex = findFlightIndex(flightID);

        // Display booking details
        String details = "===== BOOKING DETAILS =====\n\n" +
                        "Ticket ID: " + bookingIDs[bookingIndex] + "\n" +
                        "Passenger: " + passengerNames[bookingIndex] + "\n" +
                        "Flight ID: " + flightID + "\n";

        if (flightIndex != -1) {
            details += "Route: " + origins[flightIndex] + " → " +
                      destinations[flightIndex] + "\n" +
                      "Price: $" + String.format("%.2f", ticketPrices[flightIndex]);
        }

        JOptionPane.showMessageDialog(null, details,
            "Booking Details", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * C. Cancel Booking - Cancel a booking and refund seat
     */
    private static void cancelBooking() {
        // Ask for booking ID
        String input = JOptionPane.showInputDialog(null,
            "Enter Booking/Ticket ID to cancel:",
            "Cancel Booking",
            JOptionPane.QUESTION_MESSAGE);

        if (input == null || input.trim().isEmpty()) {
            return;
        }

        int ticketID;
        try {
            ticketID = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                "Invalid Ticket ID! Please enter a number.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Search for booking
        int bookingIndex = findBookingIndex(ticketID);

        if (bookingIndex == -1) {
            JOptionPane.showMessageDialog(null,
                "Booking not found!",
                "Not Found",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Confirm cancellation
        String passengerName = passengerNames[bookingIndex];
        String flightID = bookedFlightIDs[bookingIndex];

        int confirm = JOptionPane.showConfirmDialog(null,
            "Cancel booking for " + passengerName + " on flight " + flightID + "?",
            "Confirm Cancellation",
            JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // Step 1: Retrieve the booked flight ID
        String bookedFlightID = bookedFlightIDs[bookingIndex];

        // Step 2: Find that flight and increment seats available
        int flightIndex = findFlightIndex(bookedFlightID);
        if (flightIndex != -1) {
            seatsAvailable[flightIndex]++; // Give the seat back
        }

        // Step 3: Clear the booking data
        bookingIDs[bookingIndex] = 0;
        passengerNames[bookingIndex] = null;
        bookedFlightIDs[bookingIndex] = null;

        JOptionPane.showMessageDialog(null,
            "Booking cancelled successfully!\nSeat has been refunded.",
            "Cancellation Successful",
            JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * D. Revenue Report - Calculate total expected revenue
     */
    private static void showRevenueReport() {
        StringBuilder report = new StringBuilder();
        report.append("===== REVENUE REPORT =====\n\n");
        report.append(String.format("%-12s %-15s %-6s %10s\n",
            "Flight ID", "Route", "Sold", "Revenue"));
        report.append("─".repeat(60)).append("\n");

        double totalRevenue = 0.0;
        int totalSeatsSold = 0;

        // Loop through all flights
        for (int i = 0; i < MAX_FLIGHTS; i++) {
            // Calculate seats sold and revenue
            int seatsSold = totalSeats[i] - seatsAvailable[i];
            double flightRevenue = seatsSold * ticketPrices[i];
            totalRevenue += flightRevenue;
            totalSeatsSold += seatsSold;

            String route = origins[i].substring(0, Math.min(3, origins[i].length())) +
                          "→" +
                          destinations[i].substring(0, Math.min(3, destinations[i].length()));

            report.append(String.format("%-12s %-15s %-6d $%9.2f\n",
                flightIDs[i], route, seatsSold, flightRevenue));
        }

        report.append("─".repeat(60)).append("\n");
        report.append(String.format("Total Seats Sold: %d\n", totalSeatsSold));
        report.append(String.format("TOTAL REVENUE: $%.2f", totalRevenue));

        JOptionPane.showMessageDialog(null, report.toString(),
            "Revenue Report", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Helper: Generate random ticket ID
     */
    private static int generateTicketID() {
        int ticketID;
        boolean unique;

        do {
            ticketID = 10000 + random.nextInt(90000); // 5-digit ticket ID
            unique = true;

            // Check if ID already exists
            for (int i = 0; i < MAX_BOOKINGS; i++) {
                if (bookingIDs[i] == ticketID) {
                    unique = false;
                    break;
                }
            }
        } while (!unique);

        return ticketID;
    }

    /**
     * Helper: Find booking index by ticket ID
     */
    private static int findBookingIndex(int ticketID) {
        for (int i = 0; i < MAX_BOOKINGS; i++) {
            if (bookingIDs[i] == ticketID) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Helper: Find flight index by flight ID
     */
    private static int findFlightIndex(String flightID) {
        for (int i = 0; i < MAX_FLIGHTS; i++) {
            if (flightIDs[i] != null && flightIDs[i].equalsIgnoreCase(flightID)) {
                return i;
            }
        }
        return -1;
    }
}
