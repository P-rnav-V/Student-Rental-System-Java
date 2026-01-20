public class Listing {
    String id;
    String city;
    String area;
    double rent;
    DateRange availability;
    ListingStatus status;

    public Listing(String id, String city, String area, Double rent, DateRange availability, ListingStatus status){
        //VALIDATION to check if listing has a valid ID
        if (id == null){
            throw new IllegalArgumentException("Error! ID not entered");
        }
        //validation to ensure rent is positive
        if (rent < 0){
            throw new IllegalArgumentException("Error! invalid rent. Value must exceed 0");
        }
        //validation to ensure valid availability dates
        if (availability == null || !availability.isValid()){
            throw new IllegalArgumentException("Not Available. Choose new date.");
        }

        this.id = id;
        this.city = city;
        this.area = area;
        this.rent = rent;
        this.availability = availability;
        this.status = status;
    }
}
