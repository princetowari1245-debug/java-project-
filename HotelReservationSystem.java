import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class HotelReservationSystem {
    static class Room {
        final int number;
        final String category;
        final double pricePerNight;
        Room(int number, String category, double price) {
            this.number = number; this.category = category; this.pricePerNight = price;
        }
    }
    static class Booking {
        final String id, guest;
        final Room room;
        final LocalDate checkIn, checkOut;
        final double amount;
        Booking(String id, String guest, Room room, LocalDate in, LocalDate out) {
            this.id=id; this.guest=guest; this.room=room; this.checkIn=in; this.checkOut=out;
            this.amount = ChronoUnit.DAYS.between(in, out) * room.pricePerNight;
        }
        boolean overlaps(LocalDate in, LocalDate out) {
            return checkIn.isBefore(out) && in.isBefore(checkOut);
        }
        void print() {
            System.out.printf("Booking: %s | Guest: %s | Room: %d (%s) | %s to %s | Total: ₹%.2f%n",
                id, guest, room.number, room.category, checkIn, checkOut, amount);
        }
    }
    private static final Scanner sc = new Scanner(System.in);
    private static final List<Room> rooms = new ArrayList<>();
    private static final List<Booking> bookings = new ArrayList<>();
    private static final Path FILE = Paths.get("bookings.txt");

    private static void setupRooms() {
        for (int i=101;i<=105;i++) rooms.add(new Room(i,"Standard",2000));
        for (int i=201;i<=204;i++) rooms.add(new Room(i,"Deluxe",3500));
        for (int i=301;i<=302;i++) rooms.add(new Room(i,"Suite",6000));
        loadBookings();
    }
    private static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return LocalDate.parse(sc.nextLine().trim()); }
            catch (Exception e) { System.out.println("Use date format YYYY-MM-DD."); }
        }
    }
    private static boolean available(Room room, LocalDate in, LocalDate out) {
        for (Booking b : bookings)
            if (b.room.number == room.number && b.overlaps(in,out)) return false;
        return true;
    }
    private static void searchRooms() {
        LocalDate in=readDate("Check-in (YYYY-MM-DD): ");
        LocalDate out=readDate("Check-out (YYYY-MM-DD): ");
        if (!out.isAfter(in)) { System.out.println("Check-out must be after check-in."); return; }
        System.out.println("Available rooms:");
        boolean found=false;
        for (Room r:rooms) if (available(r,in,out)) {
            System.out.printf("Room %d | %-8s | ₹%.2f per night%n",r.number,r.category,r.pricePerNight);
            found=true;
        }
        if (!found) System.out.println("No rooms available for those dates.");
    }
    private static void bookRoom() {
        System.out.print("Guest name: ");
        String guest=sc.nextLine().trim();
        if (guest.isEmpty()) { System.out.println("Guest name is required."); return; }
        LocalDate in=readDate("Check-in (YYYY-MM-DD): ");
        LocalDate out=readDate("Check-out (YYYY-MM-DD): ");
        if (!out.isAfter(in)) { System.out.println("Check-out must be after check-in."); return; }
        System.out.println("Available rooms:");
        List<Room> free=new ArrayList<>();
        for(Room r:rooms) if(available(r,in,out)) {
            free.add(r);
            System.out.printf("%d - %s - ₹%.2f/night%n",r.number,r.category,r.pricePerNight);
        }
        if(free.isEmpty()){System.out.println("No rooms available.");return;}
        System.out.print("Enter room number: ");
        int number;
        try { number=Integer.parseInt(sc.nextLine().trim()); }
        catch(Exception e){System.out.println("Invalid room number.");return;}
        Room selected=null;
        for(Room r:free) if(r.number==number) selected=r;
        if(selected==null){System.out.println("That room is not available.");return;}
        long nights=ChronoUnit.DAYS.between(in,out);
        double total=nights*selected.pricePerNight;
        System.out.printf("Total payment: ₹%.2f for %d night(s). Confirm payment? (yes/no): ",total,nights);
        if(!sc.nextLine().trim().equalsIgnoreCase("yes")){System.out.println("Booking cancelled.");return;}
        String id="CA"+(1000+bookings.size()+1);
        Booking b=new Booking(id,guest,selected,in,out);
        bookings.add(b); saveBookings();
        System.out.println("Payment simulated successfully. Booking confirmed!");
        b.print();
    }
    private static void viewBookings() {
        if(bookings.isEmpty()){System.out.println("No bookings found.");return;}
        for(Booking b:bookings)b.print();
    }
    private static void cancelBooking() {
        System.out.print("Enter booking ID: ");
        String id=sc.nextLine().trim();
        boolean removed=bookings.removeIf(b->b.id.equalsIgnoreCase(id));
        if(removed){saveBookings();System.out.println("Booking cancelled. (Demo refund; no real payment was taken.)");}
        else System.out.println("Booking ID not found.");
    }
    private static void saveBookings() {
        try(BufferedWriter w=Files.newBufferedWriter(FILE)){
            for(Booking b:bookings){
                w.write(String.join("|",b.id,b.guest,Integer.toString(b.room.number),
                    b.checkIn.toString(),b.checkOut.toString())); w.newLine();
            }
        }catch(IOException e){System.out.println("Could not save bookings: "+e.getMessage());}
    }
    private static void loadBookings() {
        if(!Files.exists(FILE))return;
        try{
            for(String line:Files.readAllLines(FILE)){
                String[] p=line.split("\\\\|", -1);
                if(p.length!=5)continue;
                int roomNo=Integer.parseInt(p[2]); Room room=null;
                for(Room r:rooms)if(r.number==roomNo)room=r;
                if(room!=null)bookings.add(new Booking(p[0],p[1],room,LocalDate.parse(p[3]),LocalDate.parse(p[4])));
            }
        }catch(Exception e){System.out.println("Some saved bookings could not be loaded.");}
    }
    public static void main(String[] args) {
        setupRooms();
        while(true){
            System.out.println("\\n=== HOTEL RESERVATION SYSTEM ===");
            System.out.println("1. Search rooms  2. Book room  3. View bookings  4. Cancel booking  5. Exit");
            System.out.print("Choose: ");
            switch(sc.nextLine().trim()){
                case "1" -> searchRooms();
                case "2" -> bookRoom();
                case "3" -> viewBookings();
                case "4" -> cancelBooking();
                case "5" -> {saveBookings();System.out.println("Data saved. Goodbye!");return;}
                default -> System.out.println("Invalid option.");
            }
        }
    }
}
