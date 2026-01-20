import java.time.LocalDate;

public class DateRange {
    private LocalDate startDate;
    private LocalDate endDate;

    public DateRange(LocalDate startDate, LocalDate endDate){
        //Date validations
        if (startDate == null || endDate == null){
            throw new IllegalArgumentException("Error! invalid date range");
        }

        if (!startDate.isBefore(endDate)){
            throw new IllegalArgumentException("Error! invalid date range");
        }

        this.startDate = startDate;
        this.endDate = endDate;
    }
    //To check if the date range is valid
    public boolean isValid(){
        return startDate != null && endDate != null && startDate.isBefore(endDate);
    }
    //To check if date range overlaps with another
    public boolean overlaps(DateRange other){
        if (other == null) return false;
        return this.startDate.isBefore(other.endDate) && other.startDate.isBefore(this.endDate);
    }
    //To check if date range fully contains another range
    public boolean contains(DateRange other){
        if (other == null) return false;
        return (this.startDate.isBefore(other.startDate) || this.startDate.isEqual(other.startDate))
            && (this.endDate.isAfter(other.endDate) || this.endDate.isEqual(other.endDate));
    }
    //Date getters
    public LocalDate getStartDate(){
        return startDate;
    }

    public LocalDate getEndDate(){
        return endDate;
    }
}
