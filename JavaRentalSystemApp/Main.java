import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentRentalsSystem system = new StudentRentalsSystem();
    private static List<Listing> lastSearchResults;

    public static void main(String[] args) {

        seedListings(); // Pre-existing listings (20)

        System.out.println("=== Student Rentals System ===");

        Student student = createStudent();
        studentMenu(student);
    }

    /* ================= STUDENT ================= */

    private static Student createStudent() {
        System.out.print("Student name: ");
        String name = scanner.nextLine();

        System.out.print("Student email: ");
        String email = scanner.nextLine();

        return new Student(name, email);
    }

    private static void studentMenu(Student student) {
        boolean running = true;

        while (running) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Search listings");
            System.out.println("2. Sort last search results");
            System.out.println("3. Submit booking request");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            int option = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (option) {
                    case 1 -> searchListings();
                    case 2 -> sortResults();
                    case 3 -> submitBooking(student);
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    /* ================= FEATURES ================= */

    private static void searchListings() {
        System.out.print("Keyword (city/area, leave blank for any): ");
        String keyword = scanner.nextLine();

        DateRange dateRange = readDateRange();

        System.out.print("Min rent: ");
        double minRent = scanner.nextDouble();

        System.out.print("Max rent: ");
        double maxRent = scanner.nextDouble();
        scanner.nextLine();

        SearchCriteria criteria = new SearchCriteria(keyword, dateRange, minRent, maxRent);

        lastSearchResults = system.search(criteria);

        if (lastSearchResults.isEmpty()) {
            System.out.println("No listings found.");
            return;
        }

        System.out.println("\nSearch Results:");
        for (Listing l : lastSearchResults) {
            System.out.println(
                    l.id + " | " +
                    l.city + " | " +
                    l.area + " | £" +
                    l.rent + " | " +
                    l.status
            );
        }
    }

    private static void sortResults() {
        if (lastSearchResults == null || lastSearchResults.isEmpty()) {
            System.out.println("No search results to sort.");
            return;
        }

        System.out.print("Sort ascending? (true/false): ");
        boolean ascending = scanner.nextBoolean();
        scanner.nextLine();

        List<Listing> sorted = system.sortResults(lastSearchResults, ascending);

        for (Listing l : sorted) {
            System.out.println(l.id + " | £" + l.rent);
        }
    }

    private static void submitBooking(Student student) {
        System.out.print("Listing ID: ");
        String listingId = scanner.nextLine();

        DateRange requestedStay = readDateRange();

        BookingRequest request = system.submitRequest(student, listingId, requestedStay);

        System.out.println("Booking request submitted.");
        System.out.println("Request ID: " + request.id);
        System.out.println("Status: " + request.getStatus());
    }

    /* ================= UTIL ================= */

    private static DateRange readDateRange() {
        System.out.print("Start date (YYYY-MM-DD): ");
        LocalDate start = LocalDate.parse(scanner.nextLine());

        System.out.print("End date (YYYY-MM-DD): ");
        LocalDate end = LocalDate.parse(scanner.nextLine());

        return new DateRange(start, end);
    }

    /* ================= SEED DATA ================= */

    private static void seedListings() {
        // London (4)
        system.addListing(new Listing("LON-01", "London", "Soho", 750.0,
                new DateRange(LocalDate.of(2026, 1, 15), LocalDate.of(2026, 6, 30)), ListingStatus.ACTIVE));
        system.addListing(new Listing("LON-02", "London", "Westminster", 980.0,
                new DateRange(LocalDate.of(2026, 2, 1), LocalDate.of(2026, 9, 1)), ListingStatus.ACTIVE));
        system.addListing(new Listing("LON-03", "London", "Mayfair", 1200.0,
                new DateRange(LocalDate.of(2026, 3, 10), LocalDate.of(2026, 12, 15)), ListingStatus.ACTIVE));
        system.addListing(new Listing("LON-04", "London", "Camden", 820.0,
                new DateRange(LocalDate.of(2026, 4, 1), LocalDate.of(2026, 8, 31)), ListingStatus.ACTIVE));

        // Manchester (4)
        system.addListing(new Listing("MAN-01", "Manchester", "Northern Quarter", 700.0,
                new DateRange(LocalDate.of(2026, 1, 5), LocalDate.of(2026, 5, 20)), ListingStatus.ACTIVE));
        system.addListing(new Listing("MAN-02", "Manchester", "Didsbury", 650.0,
                new DateRange(LocalDate.of(2026, 2, 10), LocalDate.of(2026, 7, 10)), ListingStatus.ACTIVE));
        system.addListing(new Listing("MAN-03", "Manchester", "Deansgate", 860.0,
                new DateRange(LocalDate.of(2026, 3, 1), LocalDate.of(2026, 10, 1)), ListingStatus.ACTIVE));
        system.addListing(new Listing("MAN-04", "Manchester", "Salford Quays", 780.0,
                new DateRange(LocalDate.of(2026, 4, 15), LocalDate.of(2026, 11, 30)), ListingStatus.ACTIVE));

        // Cardiff (4)
        system.addListing(new Listing("CAR-01", "Cardiff", "Cathays", 520.0,
                new DateRange(LocalDate.of(2026, 1, 20), LocalDate.of(2026, 6, 20)), ListingStatus.ACTIVE));
        system.addListing(new Listing("CAR-02", "Cardiff", "Roath", 540.0,
                new DateRange(LocalDate.of(2026, 2, 1), LocalDate.of(2026, 7, 31)), ListingStatus.ACTIVE));
        system.addListing(new Listing("CAR-03", "Cardiff", "Adamsdown", 500.0,
                new DateRange(LocalDate.of(2026, 3, 5), LocalDate.of(2026, 9, 5)), ListingStatus.ACTIVE));
        system.addListing(new Listing("CAR-04", "Cardiff", "Pontcanna", 680.0,
                new DateRange(LocalDate.of(2026, 4, 1), LocalDate.of(2026, 12, 1)), ListingStatus.ACTIVE));

        // Belfast (4)
        system.addListing(new Listing("BEL-01", "Belfast", "Cathedral Quarter", 610.0,
                new DateRange(LocalDate.of(2026, 1, 12), LocalDate.of(2026, 6, 12)), ListingStatus.ACTIVE));
        system.addListing(new Listing("BEL-02", "Belfast", "Stranmillis", 560.0,
                new DateRange(LocalDate.of(2026, 2, 15), LocalDate.of(2026, 8, 15)), ListingStatus.ACTIVE));
        system.addListing(new Listing("BEL-03", "Belfast", "Lisburn Road", 590.0,
                new DateRange(LocalDate.of(2026, 3, 1), LocalDate.of(2026, 10, 15)), ListingStatus.ACTIVE));
        system.addListing(new Listing("BEL-04", "Belfast", "Titanic Quarter", 740.0,
                new DateRange(LocalDate.of(2026, 5, 1), LocalDate.of(2026, 12, 20)), ListingStatus.ACTIVE));

        // Edinburgh (4)
        system.addListing(new Listing("EDI-01", "Edinburgh", "Old Town", 790.0,
                new DateRange(LocalDate.of(2026, 1, 8), LocalDate.of(2026, 6, 8)), ListingStatus.ACTIVE));
        system.addListing(new Listing("EDI-02", "Edinburgh", "New Town", 920.0,
                new DateRange(LocalDate.of(2026, 2, 1), LocalDate.of(2026, 9, 30)), ListingStatus.ACTIVE));
        system.addListing(new Listing("EDI-03", "Edinburgh", "Leith", 720.0,
                new DateRange(LocalDate.of(2026, 3, 20), LocalDate.of(2026, 11, 20)), ListingStatus.ACTIVE));
        system.addListing(new Listing("EDI-04", "Edinburgh", "Marchmont", 760.0,
                new DateRange(LocalDate.of(2026, 4, 10), LocalDate.of(2026, 12, 10)), ListingStatus.ACTIVE));
    }
}
