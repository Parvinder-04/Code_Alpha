import java.io.*;
import java.util.*;
class Room {
    String roomType;
    int roomNumber;
    boolean isBooked;
    public Room(String roomType, int roomNumber) {
        this.roomType = roomType;
        this.roomNumber = roomNumber;
        this.isBooked = false;
    }
    public String toString() {
        return "Room " + roomNumber + " (" + roomType + ") - " + (isBooked ? "Booked" : "Available");
    }
}
class Booking implements Serializable {
    String name;
    int roomNumber;
    String roomType;
    public Booking(String name, int roomNumber, String roomType) {
        this.name = name;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
    }
    public String toString() {
        return "Booking: " + name + " -> Room " + roomNumber + " (" + roomType + ")";
    }
}
public class HotelReservationSystem {
    private static ArrayList<Room> rooms = new ArrayList<>();
    private static ArrayList<Booking> bookings = new ArrayList<>();
    private static final String FILENAME = "bookings.ser";
    public static void main(String[] args) {
        loadBookings();
        initializeRooms();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n>>> Hotel Reservation System <<<");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View All Bookings");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    displayRooms();
                    break;
                case 2:
                    bookRoom(sc);
                    break;
                case 3:
                    cancelBooking(sc);
                    break;
                case 4:
                    viewBookings();
                    break;
                case 5:
                    saveBookings();
                    System.out.println("Thank you for using the Hotel Reservation System!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }
    private static void initializeRooms() {
        if (!rooms.isEmpty()) return;
        for (int i = 1; i <= 5; i++) rooms.add(new Room("Standard", i));
        for (int i = 6; i <= 8; i++) rooms.add(new Room("Deluxe", i));
        for (int i = 9; i <= 10; i++) rooms.add(new Room("Suite", i));
        for (Booking b : bookings) {
            for (Room r : rooms) {
                if (r.roomNumber == b.roomNumber) {
                    r.isBooked = true;
                }
            }
        }
    }
    private static void displayRooms() {
        System.out.println("\n--- Room List ---");
        for (Room r : rooms) {
            System.out.println(r);
        }
    }
    private static void bookRoom(Scanner sc) {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter desired room type (Standard/Deluxe/Suite): ");
        String type = sc.nextLine();
        for (Room r : rooms) {
            if (r.roomType.equalsIgnoreCase(type) && !r.isBooked) {
                r.isBooked = true;
                Booking b = new Booking(name, r.roomNumber, r.roomType);
                bookings.add(b);
                System.out.println("Room booked successfully!");
                System.out.println(b);
                return;
            }
        }
        System.out.println("Sorry, no available " + type + " rooms.");
    }
    private static void cancelBooking(Scanner sc) {
        System.out.print("Enter your name to cancel booking: ");
        String name = sc.nextLine();
        Booking toRemove = null;
        for (Booking b : bookings) {
            if (b.name.equalsIgnoreCase(name)) {
                toRemove = b;
                break;
            }
        }
        if (toRemove != null) {
            bookings.remove(toRemove);
            for (Room r : rooms) {
                if (r.roomNumber == toRemove.roomNumber) {
                    r.isBooked = false;
                }
            }
            System.out.println("Booking cancelled successfully.");
        } else {
            System.out.println("Booking not found.");
        }
    }
    private static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No current bookings.");
        } else {
            System.out.println("\n--- All Bookings ---");
            for (Booking b : bookings) {
                System.out.println(b);
            }
        }
    }
    private static void saveBookings() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILENAME))) {
            out.writeObject(bookings);
        } catch (IOException e) {
            System.out.println("Failed to save bookings.");
        }
    }
    @SuppressWarnings("unchecked")
    private static void loadBookings() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILENAME))) {
            bookings = (ArrayList<Booking>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            bookings = new ArrayList<>();
        }
    }
}