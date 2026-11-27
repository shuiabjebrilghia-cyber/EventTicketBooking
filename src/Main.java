
public class Main {

    public static void main(String[] args) {

        // Create EventManager
        EventManager manager = new EventManager();

        System.out.println("==================================");
        System.out.println("     EVENT TICKET BOOKING SYSTEM");
        System.out.println("==================================");

        // 1. Create three events
        Event event1 = new Event(
            "EV001",
            "Music Concert",
            "Accra International Conference Centre",
            150.00,
            100
        );

        Event event2 = new Event(
            "EV002",
            "Technology Conference",
            "University of Ghana",
            200.00,
            50
        );

        Event event3 = new Event(
            "EV003",
            "Comedy Night",
            "National Theatre, Accra",
            100.00,
            30
        );

        // 2. Add events to manager
        manager.addEvent(event1);
        manager.addEvent(event2);
        manager.addEvent(event3);

        // Test duplicate event ID
        System.out.println("\nTesting duplicate event ID:");

        manager.addEvent(new Event(
            "EV001",
            "Duplicate Event",
            "Accra",
            50.00,
            20
        ));

        // 3. Display all events
        manager.displayEvents();

        // 4. Book tickets for different events
        System.out.println("\n===== BOOKING TICKETS =====");

        manager.bookEventTickets("EV001", 20);
        manager.bookEventTickets("EV002", 15);
        manager.bookEventTickets("EV003", 10);

        // 5. Book tickets until one event is sold out
        System.out.println("\n===== SELLING OUT EVENT =====");

        manager.bookEventTickets("EV001", 80);

        // 6. Attempt to book more tickets than available
        System.out.println("\n===== TESTING INVALID BOOKING =====");

        manager.bookEventTickets("EV001", 5);

        // 7. Cancel some tickets
        System.out.println("\n===== CANCELLING TICKETS =====");

        manager.cancelEventTickets("EV002", 5);

        // 8. Attempt to cancel more tickets than sold
        System.out.println("\n===== TESTING INVALID CANCELLATION =====");

        manager.cancelEventTickets("EV003", 20);

        // 9. Display available events
        manager.displayAvailableEvents();

        // 10. Calculate total revenue
        System.out.println("\n===== TOTAL REVENUE =====");

        System.out.printf(
            "Total Revenue: GH₵%.2f%n",
            manager.calculateTotalRevenue()
        );

        // Final event information
        System.out.println("\n===== FINAL EVENT SUMMARY =====");

        manager.displayEvents();

        System.out.println("\nProgram execution completed successfully.");
    }
}
