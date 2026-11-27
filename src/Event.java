
public class Event {

    // Private attributes
    private String eventId;
    private String eventName;
    private String venue;
    private double ticketPrice;
    private int totalTickets;
    private int ticketsSold;

    // Constructor
    public Event(String eventId, String eventName, String venue,
                 double ticketPrice, int totalTickets) {

        if (eventId == null || eventId.trim().isEmpty()) {
            throw new IllegalArgumentException("Event ID cannot be empty.");
        }

        if (eventName == null || eventName.trim().isEmpty()) {
            throw new IllegalArgumentException("Event name cannot be empty.");
        }

        if (venue == null || venue.trim().isEmpty()) {
            throw new IllegalArgumentException("Venue cannot be empty.");
        }

        if (ticketPrice <= 0) {
            throw new IllegalArgumentException("Ticket price must be greater than zero.");
        }

        if (totalTickets <= 0) {
            throw new IllegalArgumentException("Total tickets must be greater than zero.");
        }

        this.eventId = eventId;
        this.eventName = eventName;
        this.venue = venue;
        this.ticketPrice = ticketPrice;
        this.totalTickets = totalTickets;
        this.ticketsSold = 0;
    }

    // Getters
    public String getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public String getVenue() {
        return venue;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public int getTicketsSold() {
        return ticketsSold;
    }

    // Setters
    public void setEventName(String eventName) {
        if (eventName == null || eventName.trim().isEmpty()) {
            throw new IllegalArgumentException("Event name cannot be empty.");
        }
        this.eventName = eventName;
    }

    public void setVenue(String venue) {
        if (venue == null || venue.trim().isEmpty()) {
            throw new IllegalArgumentException("Venue cannot be empty.");
        }
        this.venue = venue;
    }

    public void setTicketPrice(double ticketPrice) {
        if (ticketPrice <= 0) {
            throw new IllegalArgumentException("Ticket price must be greater than zero.");
        }
        this.ticketPrice = ticketPrice;
    }

    public void setTotalTickets(int totalTickets) {
        if (totalTickets <= 0) {
            throw new IllegalArgumentException("Total tickets must be greater than zero.");
        }

        if (totalTickets < ticketsSold) {
            throw new IllegalArgumentException(
                "Total tickets cannot be less than tickets already sold."
            );
        }

        this.totalTickets = totalTickets;
    }

    // Book tickets
    public boolean bookTickets(int quantity) {

        if (quantity <= 0) {
            System.out.println("Booking quantity must be greater than zero.");
            return false;
        }

        if (quantity > getAvailableTickets()) {
            System.out.println("Booking failed! Not enough tickets available.");
            return false;
        }

        ticketsSold += quantity;

        System.out.println(quantity + " ticket(s) booked successfully for "
                           + eventName + ".");

        return true;
    }

    // Cancel tickets
    public boolean cancelTickets(int quantity) {

        if (quantity <= 0) {
            System.out.println("Cancellation quantity must be greater than zero.");
            return false;
        }

        if (quantity > ticketsSold) {
            System.out.println("Cancellation failed! Not enough tickets have been sold.");
            return false;
        }

        ticketsSold -= quantity;

        System.out.println(quantity + " ticket(s) cancelled successfully for "
                           + eventName + ".");

        return true;
    }

    // Get available tickets
    public int getAvailableTickets() {
        return totalTickets - ticketsSold;
    }

    // Calculate revenue
    public double calculateRevenue() {
        return ticketsSold * ticketPrice;
    }

    // Display event information
    @Override
    public String toString() {

        return "\nEvent ID: " + eventId +
               "\nEvent Name: " + eventName +
               "\nVenue: " + venue +
               "\nTicket Price: GH₵" + String.format("%.2f", ticketPrice) +
               "\nTotal Tickets: " + totalTickets +
               "\nTickets Sold: " + ticketsSold +
               "\nAvailable Tickets: " + getAvailableTickets() +
               "\nRevenue: GH₵" + String.format("%.2f", calculateRevenue());
    }
}
