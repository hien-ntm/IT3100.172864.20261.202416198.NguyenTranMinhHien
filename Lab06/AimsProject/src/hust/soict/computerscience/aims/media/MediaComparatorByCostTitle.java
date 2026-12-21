package hust.soict.computerscience.aims.media;
import java.util.Comparator;

public class MediaComparatorByCostTitle implements Comparator<Media> {
    @Override
    public int compare(Media m1, Media m2) {
        int byCost = Float.compare(m2.getCost(), m1.getCost());   // swapped: decreasing
        if (byCost != 0) {
            return byCost;
        }
        return m1.getTitle().compareToIgnoreCase(m2.getTitle());
    }
}