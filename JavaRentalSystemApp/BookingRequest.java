public class BookingRequest {
    String id;
    Student student;
    Listing listing;
    DateRange requestedStay;
    BookingStatus status;

    public BookingRequest(String id, Student student, Listing listing, DateRange requestedStay, BookingStatus status){
        //Validation to check if requested dates are valid
        if (requestedStay == null || !requestedStay.isValid()){
            throw new IllegalArgumentException("Error! booking dates not valid");
        }
        this.id = id;
        this.student = student;
        this.listing = listing;
        this.requestedStay = requestedStay;
        this.status = BookingStatus.PENDING;
    }
    public BookingStatus getStatus(){ //Getter for status
        return status;
    }

    public void approve(){
        status = BookingStatus.APPROVED;
    }

    public void reject(){
        status = BookingStatus.REJECTED;
    }

    public void cancel(){
        status = BookingStatus.CANCELLED;
    }

    public DateRange getRequestedStay(){
        return requestedStay;
    }

    public Listing getListing(){ //Getter for listing
        return listing;
    }
}
