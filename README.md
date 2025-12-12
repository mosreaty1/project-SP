# Travel Agency Booking System

A simple Java-based travel booking system that allows users to search for flights and book seats using parallel arrays and GUI dialogs.

## Features

### Core Functionalities
1. **Search Flights** - Search available flights by origin and destination cities
2. **Book a Flight** - Book a seat on an available flight and receive a ticket
3. **View Booking** - View details of an existing booking
4. **Cancel Booking** - Cancel a booking and get the seat refunded
5. **Revenue Report** - View revenue generated from all flight bookings

### GUI Interface (Bonus Feature)
- Complete GUI using `javax.swing.JOptionPane`
- All inputs and outputs through pop-up dialogs
- User-friendly message boxes for errors and confirmations

## Data Structures

### Flight Data (10 flights)
- Flight IDs (e.g., "AIU101", "EGYPT99")
- Origin cities
- Destination cities
- Available seats
- Ticket prices

### Booking Data (up to 100 bookings)
- Unique booking/ticket IDs
- Passenger names
- Booked flight IDs (linking bookings to flights)

## Sample Flights

The system comes pre-loaded with 10 sample flights:

| Flight ID | Route | Available Seats | Price |
|-----------|-------|-----------------|-------|
| AIU101 | Cairo → Dubai | 50 | $250.00 |
| EGYPT99 | Alexandria → London | 30 | $450.00 |
| SKY202 | Cairo → Paris | 45 | $400.00 |
| AIR303 | Luxor → Rome | 25 | $380.00 |
| FLY404 | Cairo → New York | 60 | $800.00 |
| JET505 | Dubai → Cairo | 40 | $260.00 |
| STAR606 | Paris → Cairo | 35 | $420.00 |
| WAVE707 | London → Cairo | 0 | $460.00 |
| BLUE808 | Sharm El Sheikh → Berlin | 28 | $390.00 |
| GOLD909 | Hurghada → Madrid | 32 | $410.00 |

## How to Compile and Run

### Option 1: Using Command Line

1. **Navigate to the project directory:**
   ```bash
   cd /home/user/project-SP
   ```

2. **Compile the Java file:**
   ```bash
   javac src/com/travelagency/TravelBookingSystem.java
   ```

3. **Run the program:**
   ```bash
   java -cp src com.travelagency.TravelBookingSystem
   ```

### Option 2: Using an IDE (Eclipse, IntelliJ, NetBeans)

1. Import the project into your IDE
2. Locate `TravelBookingSystem.java` in `src/com/travelagency/`
3. Right-click and select "Run as Java Application"

## How to Use the System

### 1. Search Flights
- Select option 1 from the main menu
- Enter departure city (e.g., "Cairo")
- Enter destination city (e.g., "Dubai")
- View all available flights matching your criteria

### 2. Book a Flight
- Select option 2 from the main menu
- Enter a valid Flight ID (e.g., "AIU101")
- Enter passenger name
- Receive a unique ticket/booking ID

### 3. View Booking
- Select option 3 from the main menu
- Enter your ticket/booking ID
- View all booking details

### 4. Cancel Booking
- Select option 4 from the main menu
- Enter your ticket/booking ID
- Confirm cancellation
- Your seat will be refunded to the flight

### 5. Revenue Report
- Select option 5 from the main menu
- View total revenue from all flights
- See seats sold per flight

## Code Structure

```
project-SP/
├── src/
│   └── com/
│       └── travelagency/
│           └── TravelBookingSystem.java
└── README.md
```

## Key Implementation Details

### Parallel Arrays
The system uses two sets of parallel arrays:
- **Set A (Flights):** Stores flight information at the same index
- **Set B (Bookings):** Stores booking information at the same index

### String Matching
Uses `.equalsIgnoreCase()` for case-insensitive city name matching (e.g., "cairo" matches "Cairo")

### Seat Management
- Booking decrements `seatsAvailable`
- Cancellation increments `seatsAvailable` (refunds the seat)

### Revenue Calculation
```
Revenue = (TotalSeats - SeatsAvailable) × TicketPrice
```

## Requirements Met

- ✅ Fixed size array for flights (10 flights)
- ✅ Dynamic booking array (up to 100 bookings)
- ✅ Search flights by origin and destination
- ✅ Book flights with seat management
- ✅ Cancel bookings with seat refund
- ✅ View booking details
- ✅ Revenue report generation
- ✅ JOptionPane GUI for all inputs/outputs (Bonus: +5 marks)
- ✅ Simple, beginner-friendly code
- ✅ Comprehensive comments and documentation

## Testing Scenarios

1. **Search Test:** Search for "Cairo" to "Dubai" (should find AIU101)
2. **Book Test:** Book flight AIU101 and receive a ticket ID
3. **View Test:** View your booking using the ticket ID
4. **Full Flight Test:** Try to book WAVE707 (should show error - fully booked)
5. **Cancel Test:** Cancel your booking and verify seat is refunded
6. **Revenue Test:** Check revenue report to see earnings

## Notes

- The system validates all inputs
- Duplicate ticket IDs are automatically prevented
- Maximum 100 bookings can be stored
- Flight data is pre-loaded with 10 sample flights
- All user interaction is through GUI dialogs (no console input/output)

## Author

Created as a Java programming project demonstrating:
- Parallel arrays management
- Array searching and manipulation
- GUI programming with JOptionPane
- Simple booking system logic
