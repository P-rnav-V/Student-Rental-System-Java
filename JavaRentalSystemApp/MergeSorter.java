import java.util.*;

public class MergeSorter implements Sorter {

    
    public List<Listing> sortByRent(List<Listing> listings, boolean ascending){
        if (listings == null || listings.size() <= 1){
            return listings;
        }

        int mid = listings.size() / 2;    //splitting the listings in half

        List<Listing> left = new ArrayList<>(listings.subList(0, mid));
        List<Listing> right = new ArrayList<>(listings.subList(mid, listings.size()));

        List<Listing> sortedLeft = sortByRent(left, ascending);
        List<Listing> sortedRight = sortByRent(right, ascending);

        return merge(sortedLeft, sortedRight, ascending);
    }

    private List<Listing> merge(List<Listing> left, List<Listing> right, boolean ascending){ //method to merge sorted listings
        List<Listing> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < left.size() && j < right.size()){
            if (ascending){
                if (left.get(i).rent <= right.get(j).rent){
                    result.add(left.get(i));
                    i++;
                } else{
                    result.add(right.get(j));
                    j++;
                }
            } else{
                if (left.get(i).rent >= right.get(j).rent){
                    result.add(left.get(i));
                    i++;
                } else{
                    result.add(right.get(j));
                    j++;
                }
            }
        }

        while (i < left.size()){
            result.add(left.get(i));
            i++;
        }

        while (j < right.size()){
            result.add(right.get(j));
            j++;
        }

        return result;
    }
}
