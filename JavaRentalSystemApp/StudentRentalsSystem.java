import java.util.*;
public class StudentRentalsSystem{
    private List <Listing> listings;
    private Map <String, List<BookingRequest>> bookingRequestsByListing;
    private Sorter sorter;

    public StudentRentalsSystem(){
        this.listings = new ArrayList<>();
        this.bookingRequestsByListing = new HashMap<>();
        this.sorter = new MergeSorter();    

    }

    public void addListing(Listing listing){ //To add a new listing to the system

        //Validation for the listing
        if (listing == null){
            throw new IllegalArgumentException("Error! invalid listing");
        }
        listings.add(listing);

        if (!bookingRequestsByListing.containsKey(listing.id)){
            bookingRequestsByListing.put(listing.id, new ArrayList<>());
        }
    }

    public List<Listing> search(SearchCriteria criteria){ //Searches listings based on search criteria
        if (criteria == null){
            throw new IllegalArgumentException("Error! invalid search criteria");
        }

        List<Listing> results = new ArrayList<>();

        for (Listing listing : listings){

            if (listing.status != ListingStatus.ACTIVE){
                continue;
            }

            if (criteria.keyword != null && !criteria.keyword.trim().isEmpty()){
                String k = criteria.keyword.trim().toLowerCase();
                String city = (listing.city == null) ? "" : listing.city.toLowerCase();
                String area = (listing.area == null) ? "" : listing.area.toLowerCase();

                if (!city.contains(k) && !area.contains(k)){
                    continue;
                }
            }

            if (criteria.dateRange != null){
                if (listing.availability == null || !listing.availability.contains(criteria.dateRange)){
                    continue;
                }
            }

            if (criteria.minRent != null){
                if (listing.rent < criteria.minRent){
                    continue;
                }
            }

            if (criteria.maxRent != null){
                if (listing.rent > criteria.maxRent){
                    continue;
                }
            }

            results.add(listing);
        }

        return results;
    }

    public List<Listing> sortResults(List<Listing> results, boolean ascending){
        if (results == null){
            throw new IllegalArgumentException("Error! invalid results list");
        }
        return sorter.sortByRent(results, ascending);
    }
    
    public BookingRequest submitRequest(Student student, String listingId, DateRange requestedStay){ //To submit a booking request for a listing
        if (student == null){
            throw new IllegalArgumentException("Error! invalid student");
        }
        if (listingId == null || listingId.trim().isEmpty()){
            throw new IllegalArgumentException("Error! invalid listing ID");
        }
        if (requestedStay == null || !requestedStay.isValid()){
            throw new IllegalArgumentException("Error! booking dates not valid");
        }

        Listing listing = findListingById(listingId);
        if (listing == null){
            throw new IllegalArgumentException("Error! listing not found");
        }

        if (listing.status != ListingStatus.ACTIVE){
            throw new IllegalArgumentException("Error! listing is not active");
        }

        if (listing.availability == null || !listing.availability.contains(requestedStay)){
            throw new IllegalArgumentException("Not Available. Choose new date.");
        }

        String requestId = UUID.randomUUID().toString();
        BookingRequest request = new BookingRequest(requestId, student, listing, requestedStay, BookingStatus.PENDING);

        if (!bookingRequestsByListing.containsKey(listingId)){
            bookingRequestsByListing.put(listingId, new ArrayList<>());
        }
        bookingRequestsByListing.get(listingId).add(request);

        return request;
    }

    public boolean approveRequest(String requestId){ //To ensure booking requests get approved while preventing double booking.
        BookingRequest request = findRequestById(requestId);
        if (request == null){
            return false;
        }

        if (request.getStatus() != BookingStatus.PENDING){
            return false;
        }

        Listing listing = request.getListing();
        String listingId = listing.id;

        List<BookingRequest> requestsForListing = bookingRequestsByListing.get(listingId);
        if (requestsForListing == null){
            return false;
        }
        //This checks overlapping approved bookings
        for (BookingRequest r : requestsForListing){
            if (r.getStatus() == BookingStatus.APPROVED){
                if (r.getRequestedStay().overlaps(request.getRequestedStay())){
                    request.reject();
                    return false;
                }
            }
        }

        request.approve();
        return true;
    }

    public boolean rejectRequest(String requestId){ //To reject pending requests
        BookingRequest request = findRequestById(requestId);
        if (request == null){
            return false;
        }

        if (request.getStatus() != BookingStatus.PENDING){
            return false;
        }

        request.reject();
        return true;
    }

    private Listing findListingById(String listingId){
        for (Listing listing : listings){
            if (listing.id != null && listing.id.equals(listingId)){
                return listing;
            }
        }
        return null;
    }

    private BookingRequest findRequestById(String requestId){
        for (List<BookingRequest> list : bookingRequestsByListing.values()){
            for (BookingRequest r : list){
                if (r.id != null && r.id.equals(requestId)){
                    return r;
                }
            }
        }
        return null;
    }
    
    
}
