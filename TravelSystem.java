import javax.swing.JOptionPane;

public class TravelSystem {

    public static void main(String[] args) {

        // ===== FLIGHT DATA - 10 Flights =====
        String[] flightID = {"AIU101", "EGYPT99", "SKY202", "AIR303", "FLY404",
                             "JET505", "STAR606", "WAVE707", "BLUE808", "GOLD909"};

        String[] from = {"Cairo", "Alexandria", "Cairo", "Luxor", "Cairo",
                         "Dubai", "Paris", "London", "Sharm", "Hurghada"};

        String[] to = {"Dubai", "London", "Paris", "Rome", "New York",
                       "Cairo", "Cairo", "Cairo", "Berlin", "Madrid"};

        int[] seats = {50, 30, 45, 25, 60, 40, 35, 0, 28, 32};
        int[] totalSeats = {50, 30, 45, 25, 60, 40, 35, 20, 28, 32};

        double[] price = {250, 450, 400, 380, 800, 260, 420, 460, 390, 410};

        // ===== BOOKING DATA - Max 100 Bookings =====
        int[] ticketID = new int[100];
        String[] passengerName = new String[100];
        String[] bookedFlight = new String[100];

        // Welcome Message
        JOptionPane.showMessageDialog(null, "Welcome to Travel Agency!", "Welcome", 1);

        // Main Loop
        while (true) {

            // Show Menu
            String menu = "=== TRAVEL AGENCY ===\n\n" +
                         "1. Search Flights\n" +
                         "2. Book Flight\n" +
                         "3. View Booking\n" +
                         "4. Cancel Booking\n" +
                         "5. Revenue Report\n" +
                         "6. Exit\n\n" +
                         "Choose option:";

            String choice = JOptionPane.showInputDialog(null, menu, "Main Menu", 3);

            // If user clicks Cancel or X
            if (choice == null) {
                break;
            }

            // ===== OPTION 1: SEARCH FLIGHTS =====
            if (choice.equals("1")) {

                // Get from city
                String fromCity = JOptionPane.showInputDialog(null, "Enter FROM city:", "Search", 3);
                if (fromCity == null) continue;

                // Get to city
                String toCity = JOptionPane.showInputDialog(null, "Enter TO city:", "Search", 3);
                if (toCity == null) continue;

                // Search
                String result = "=== SEARCH RESULTS ===\n\n";
                boolean found = false;

                for (int i = 0; i < 10; i++) {
                    if (from[i].equalsIgnoreCase(fromCity) &&
                        to[i].equalsIgnoreCase(toCity) &&
                        seats[i] > 0) {

                        result += "Flight: " + flightID[i] + "\n";
                        result += "Route: " + from[i] + " → " + to[i] + "\n";
                        result += "Seats: " + seats[i] + "\n";
                        result += "Price: $" + price[i] + "\n\n";
                        found = true;
                    }
                }

                if (!found) {
                    result += "No flights found!";
                }

                JOptionPane.showMessageDialog(null, result, "Results", 1);
            }

            // ===== OPTION 2: BOOK FLIGHT =====
            else if (choice.equals("2")) {

                // Get flight ID
                String flight = JOptionPane.showInputDialog(null, "Enter Flight ID:", "Book", 3);
                if (flight == null) continue;

                // Find flight
                int flightIndex = -1;
                for (int i = 0; i < 10; i++) {
                    if (flightID[i].equalsIgnoreCase(flight)) {
                        flightIndex = i;
                        break;
                    }
                }

                // Check if flight exists
                if (flightIndex == -1) {
                    JOptionPane.showMessageDialog(null, "Flight not found!", "Error", 0);
                    continue;
                }

                // Check seats
                if (seats[flightIndex] == 0) {
                    JOptionPane.showMessageDialog(null, "No seats available!", "Sorry", 2);
                    continue;
                }

                // Get passenger name
                String name = JOptionPane.showInputDialog(null, "Enter Passenger Name:", "Book", 3);
                if (name == null) continue;

                // Find empty slot in bookings
                int bookingIndex = -1;
                for (int i = 0; i < 100; i++) {
                    if (ticketID[i] == 0) {
                        bookingIndex = i;
                        break;
                    }
                }

                // Check if bookings are full
                if (bookingIndex == -1) {
                    JOptionPane.showMessageDialog(null, "Booking system full!", "Error", 0);
                    continue;
                }

                // Make booking
                seats[flightIndex]--;  // Reduce seat

                int newTicketID = 10000 + (int)(Math.random() * 90000);
                ticketID[bookingIndex] = newTicketID;
                passengerName[bookingIndex] = name;
                bookedFlight[bookingIndex] = flightID[flightIndex];

                // Show confirmation
                String confirm = "=== BOOKING SUCCESS ===\n\n";
                confirm += "Ticket ID: " + newTicketID + "\n";
                confirm += "Passenger: " + name + "\n";
                confirm += "Flight: " + flightID[flightIndex] + "\n";
                confirm += "Route: " + from[flightIndex] + " → " + to[flightIndex] + "\n";
                confirm += "Price: $" + price[flightIndex];

                JOptionPane.showMessageDialog(null, confirm, "Booked!", 1);
            }

            // ===== OPTION 3: VIEW BOOKING =====
            else if (choice.equals("3")) {

                // Get ticket ID
                String input = JOptionPane.showInputDialog(null, "Enter Ticket ID:", "View", 3);
                if (input == null) continue;

                int ticket = Integer.parseInt(input);

                // Find booking
                int bookingIndex = -1;
                for (int i = 0; i < 100; i++) {
                    if (ticketID[i] == ticket) {
                        bookingIndex = i;
                        break;
                    }
                }

                // Check if found
                if (bookingIndex == -1) {
                    JOptionPane.showMessageDialog(null, "Booking not found!", "Error", 2);
                    continue;
                }

                // Find flight details
                String flightCode = bookedFlight[bookingIndex];
                int flightIndex = -1;
                for (int i = 0; i < 10; i++) {
                    if (flightID[i].equals(flightCode)) {
                        flightIndex = i;
                        break;
                    }
                }

                // Show details
                String details = "=== BOOKING DETAILS ===\n\n";
                details += "Ticket ID: " + ticketID[bookingIndex] + "\n";
                details += "Passenger: " + passengerName[bookingIndex] + "\n";
                details += "Flight: " + flightCode + "\n";
                if (flightIndex != -1) {
                    details += "Route: " + from[flightIndex] + " → " + to[flightIndex] + "\n";
                    details += "Price: $" + price[flightIndex];
                }

                JOptionPane.showMessageDialog(null, details, "Booking", 1);
            }

            // ===== OPTION 4: CANCEL BOOKING =====
            else if (choice.equals("4")) {

                // Get ticket ID
                String input = JOptionPane.showInputDialog(null, "Enter Ticket ID to cancel:", "Cancel", 3);
                if (input == null) continue;

                int ticket = Integer.parseInt(input);

                // Find booking
                int bookingIndex = -1;
                for (int i = 0; i < 100; i++) {
                    if (ticketID[i] == ticket) {
                        bookingIndex = i;
                        break;
                    }
                }

                // Check if found
                if (bookingIndex == -1) {
                    JOptionPane.showMessageDialog(null, "Booking not found!", "Error", 2);
                    continue;
                }

                // Confirm cancellation
                int confirm = JOptionPane.showConfirmDialog(null,
                    "Cancel booking for " + passengerName[bookingIndex] + "?",
                    "Confirm", 0);

                if (confirm == 0) {  // YES

                    // Find flight and add seat back
                    String flightCode = bookedFlight[bookingIndex];
                    for (int i = 0; i < 10; i++) {
                        if (flightID[i].equals(flightCode)) {
                            seats[i]++;  // Add seat back
                            break;
                        }
                    }

                    // Delete booking
                    ticketID[bookingIndex] = 0;
                    passengerName[bookingIndex] = null;
                    bookedFlight[bookingIndex] = null;

                    JOptionPane.showMessageDialog(null, "Booking cancelled!", "Success", 1);
                }
            }

            // ===== OPTION 5: REVENUE REPORT =====
            else if (choice.equals("5")) {

                String report = "=== REVENUE REPORT ===\n\n";
                double totalRevenue = 0;

                for (int i = 0; i < 10; i++) {
                    int sold = totalSeats[i] - seats[i];
                    double revenue = sold * price[i];
                    totalRevenue += revenue;

                    report += flightID[i] + " - Sold: " + sold + " - $" + revenue + "\n";
                }

                report += "\n======================\n";
                report += "TOTAL REVENUE: $" + totalRevenue;

                JOptionPane.showMessageDialog(null, report, "Revenue", 1);
            }

            // ===== OPTION 6: EXIT =====
            else if (choice.equals("6")) {
                break;
            }

            // Invalid choice
            else {
                JOptionPane.showMessageDialog(null, "Invalid choice!", "Error", 0);
            }
        }

        // Goodbye
        JOptionPane.showMessageDialog(null, "Thank you! Goodbye!", "Exit", 1);
    }
}
