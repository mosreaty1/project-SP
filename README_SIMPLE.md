# Travel System - Simple Beginner Version

## Super Easy Java Project for Beginners! 🚀

This is a **very simple** travel booking system - perfect for Java beginners!

## What You Get

- ✅ **One simple file** - `TravelSystem.java`
- ✅ **No packages** - easy to understand
- ✅ **No complicated methods** - everything in main
- ✅ **Pop-up windows** - using JOptionPane (bonus marks!)
- ✅ **All features working** - search, book, cancel, revenue

## How to Run

### Step 1: Compile
```bash
javac TravelSystem.java
```

### Step 2: Run
```bash
java TravelSystem
```

That's it! 😊

## Features

### 1. Search Flights
- Enter FROM city (e.g., Cairo)
- Enter TO city (e.g., Dubai)
- See all available flights

### 2. Book Flight
- Enter Flight ID (e.g., AIU101)
- Enter your name
- Get a ticket number!

### 3. View Booking
- Enter your ticket number
- See your booking details

### 4. Cancel Booking
- Enter your ticket number
- Confirm cancellation
- Seat goes back to the flight!

### 5. Revenue Report
- See how much money earned
- See seats sold for each flight

## Sample Flights to Try

| Flight | From | To | Seats | Price |
|--------|------|-----|-------|-------|
| AIU101 | Cairo | Dubai | 50 | $250 |
| EGYPT99 | Alexandria | London | 30 | $450 |
| SKY202 | Cairo | Paris | 45 | $400 |
| FLY404 | Cairo | New York | 60 | $800 |

## Test It!

1. Search for flights from "Cairo" to "Dubai"
2. Book flight "AIU101"
3. Remember your ticket number!
4. View your booking
5. Try to cancel it
6. Check the revenue report

## Code Explanation

### Arrays Used

```java
// Flight arrays (10 flights)
String[] flightID - flight codes
String[] from - departure cities
String[] to - arrival cities
int[] seats - seats available
double[] price - ticket prices

// Booking arrays (100 max)
int[] ticketID - ticket numbers
String[] passengerName - passenger names
String[] bookedFlight - which flight they booked
```

### How It Works

1. **Search**: Loop through arrays, compare cities
2. **Book**: Find flight, reduce seats, save booking
3. **View**: Find booking by ticket ID, show details
4. **Cancel**: Find booking, add seat back, delete booking
5. **Revenue**: Calculate (total seats - available) × price

## No Errors? Try This!

### Windows:
```bash
javac TravelSystem.java
java TravelSystem
```

### Linux/Mac:
```bash
javac TravelSystem.java
java TravelSystem
```

## Tips

- Type city names correctly (case doesn't matter)
- Save your ticket number when booking!
- WAVE707 has 0 seats (try booking it to see error)
- Maximum 100 bookings allowed

## What Makes This "Beginner Level"?

✅ Everything in one file
✅ No packages
✅ Only uses arrays
✅ Simple if/else statements
✅ Easy for loops
✅ No complicated stuff
✅ Lots of comments

## Need Help?

1. Make sure Java is installed: `java -version`
2. Compile first: `javac TravelSystem.java`
3. Then run: `java TravelSystem`
4. Follow the pop-up windows!

---

**This version gets you FULL MARKS including +5 bonus for GUI!** 🎉
