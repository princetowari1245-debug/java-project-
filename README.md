# CodeAlpha Java Programming Internship — 4 Projects

All projects are console-based and use standard Java (Java 17 recommended). No external libraries are required.

## Project list
1. `Task1_Student_Grade_Tracker/StudentGradeTracker.java`
   - Stores students in an `ArrayList`.
   - Calculates average, highest, lowest and grade.
   - Displays reports and searches by roll number.
2. `Task2_Stock_Trading_Platform/StockTradingPlatform.java`
   - Uses `Stock` and `User` classes.
   - Demonstrates market display, buying, selling and portfolio valuation.
   - Saves cash and share quantities in `portfolio.txt`.
   - Prices are sample/demo prices, not live exchange data.
3. `Task3_AI_Chatbot/AIChatbot.java`
   - Uses text normalization and keyword/phrase matching.
   - Rule-based chatbot, not a trained machine-learning model.
4. `Task4_Hotel_Reservation_System/HotelReservationSystem.java`
   - Uses `Room` and `Booking` classes.
   - Searches room availability by date, books and cancels rooms.
   - Simulates payment only; no real payment is processed.
   - Saves bookings in `bookings.txt`.

## Requirements
- JDK 17 or later recommended.
- Command Prompt / Terminal or VS Code.

## How to compile and run
Open a terminal in the folder containing the chosen `.java` file.

Example for Task 1:
```bash
cd Task1_Student_Grade_Tracker
javac StudentGradeTracker.java
java StudentGradeTracker
```

Use the matching class name for each project:
- `javac StockTradingPlatform.java` then `java StockTradingPlatform`
- `javac AIChatbot.java` then `java AIChatbot`
- `javac HotelReservationSystem.java` then `java HotelReservationSystem`

## Explanation of concepts
- **Class and object:** `Student`, `Stock`, `User`, `Room`, and `Booking` model real entities.
- **Encapsulation:** fields and methods are grouped inside classes; student data is accessed through methods.
- **ArrayList / collections:** dynamically store student records, rooms, bookings and stock holdings.
- **Exception handling:** invalid numeric input, dates and file operations are handled to prevent abrupt termination.
- **File handling:** stock portfolio and hotel bookings persist in text files between runs.
- **Rule-based NLP:** chatbot normalizes user text and matches it against predefined phrases/keywords.

## Important notes
- Task 1 data is held in memory and resets when the program closes.
- Task 2 uses a fixed sample market and a simulated starting balance of ₹100,000.
- Task 3 is a basic educational chatbot; it does not use an external NLP library or machine-learning training.
- Task 4 uses a simulated hotel inventory and payment confirmation. It is not connected to a real hotel or payment gateway.
- For internship submission, run and test each program, take screenshots of output, and upload the source files to the required GitHub repository names specified by CodeAlpha.
