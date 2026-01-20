public class SearchCriteria {
    String keyword;
    DateRange dateRange;
    Double minRent;
    Double maxRent;

    public SearchCriteria(String keyword, DateRange dateRange, double minRent, double maxRent){
        this.keyword = keyword;
        this.dateRange = dateRange;
        this.minRent = minRent;
        this.maxRent = maxRent;
    }
    public String getKeyword(){ //Getter for search keyword
        return keyword;
    }
    public DateRange getDateRange(){ //Getter for date range
        return dateRange;

    }

    //Min and max rent getters
    public double getminRent(){
        return minRent;
    }
    public double getMaxRent(){
        return maxRent;
    }

    
}
