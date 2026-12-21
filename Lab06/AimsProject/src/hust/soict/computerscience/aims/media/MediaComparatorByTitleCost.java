package hust.soict.computerscience.aims.media;
import java.util.Comparator;

public class MediaComparatorByTitleCost implements Comparator<Media> {
    @Override
    public int compare(Media m1, Media m2) {
        int byTitle = m1.getTitle().compareToIgnoreCase(m2.getTitle());
        if (byTitle != 0) {
            return byTitle;
        }
        return Float.compare(m2.getCost(), m1.getCost());   // arguments swapped: higher cost first
    }
}