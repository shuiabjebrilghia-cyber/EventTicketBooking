
import java.util.ArrayList;

public class EventManager {

    // Private list of events
    private ArrayList<Event> events;

    // Constructor
    public EventManager() {
        events = new ArrayList<>();
    }

    // Add an event
    public boolean addEvent(Event event) {

        if (event == null) {
            System.out.println("Cannot add an empty event.");
            return false;
        }

        if (findEvent(event.getEventId()) != null) {
            System.out.println("Event ID already exists. Event not added.");
            return false;
        }

        events.add(event);

        System.out.println("Event added successfully: "
                           + event.getEventName());

        return true;
    }

    // Find event using event ID
    public Event findEvent(String eventId) {

        for (Event event : events) {

            if (event.getEventId().equals(eventId)) {
                return event;
            }
        }

        return null;
    }

    // Book event tickets
    public boolean bookEventTickets(String eventId, int quantity) {

        Event event = findEvent(eventId);

        if (event == null) {
            System.out.println("Event not found.");
            return false;
        }

        return event.bookTickets(quantity);
    }

    // Cancel event tickets
    public boolean cancelEventTickets(String eventId, int quantity) {

        Event event = findEvent(eventId);

        if (event == null) {
            System.out.println("Event not found.");
            return false;
        }

        return event.cancelTickets(quantity);
    }

    // Display all events
    public void displayEvents() {

        if (events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }

        System.out.println("\n========== ALL EVENTS ==========");

        for (Event event : events) {
            System.out.println(event);
            System.out.println("--------------------------------");
        }
    }

    // Display events with available tickets
    public void displayAvailableEvents() {

        System.out.println("\n===== AVAILABLE EVENTS =====");

        boolean found = false;

        for (Event event : events) {

            if (event.getAvailableTickets() > 0) {
                System.out.println(event);
                System.out.println("--------------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No events currently have available tickets.");
        }
    }

    // Calculate total revenue from all events
    public double calculateTotalRevenue() {

        double totalRevenue = 0;

        for (Event event : events) {
            totalRevenue += event.calculateRevenue();
        }

        return totalRevenue;
    }
}
