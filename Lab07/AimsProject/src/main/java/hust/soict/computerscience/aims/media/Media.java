package hust.soict.computerscience.aims.media;
import java.util.Objects;
import java.util.Comparator;

public abstract class Media implements Comparable<Media> {
    private static int nbMedia = 0; // class member: how many media have been created
    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();
    
    private int id;
    private String title;
    private String category;
    private float cost;

    public Media(String title) {
        checkTitle(title);
        this.id = ++nbMedia;
        this.title = title;
    }

    public Media(String title, String category, float cost) {
        this(title);
        this.category = category;
        this.cost = checkCost(cost);
    }

    // Data constraints: invalid values are rejected, so no invalid object is ever created
    private static void checkTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be blank");
        }
    }

    private static float checkCost(float cost) {
        if (Float.isNaN(cost) || Float.isInfinite(cost) || cost < 0) {
            throw new IllegalArgumentException("Cost must be a non-negative number: " + cost);
        }
        return cost;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public float getCost() { return cost; }

    // Kept only for TestPassingParameter (Lab 4 §10)
    public void setTitle(String title) { checkTitle(title); this.title = title; }

    // Keyword match: true if the title contains ANY keyword, ignoring case
    public boolean isMatch(String keywords) {
        if (title == null || keywords == null || keywords.isBlank()) {
            return false;
        }
        String lowerTitle = title.toLowerCase();
        for (String word : keywords.trim().toLowerCase().split("\\s+")) {
            if (lowerTitle.contains(word)) {
                return true;
            }
        }
        return false;
    }

    // Two media are equal if they have the same title and the same cost (Lab 7, section 12)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Media)) return false;   // false for null, and no ClassCastException
        Media other = (Media) obj;
        return Objects.equals(title, other.title)
                && Float.compare(cost, other.cost) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, cost);
    }

    // Natural ordering: by title (alphabetical, ignoring case), then by cost (higher cost first).
    // Consistent with equals(): returns 0 only for media with the same title and cost.
    @Override
    public int compareTo(Media other) {
        Objects.requireNonNull(other, "Cannot compare a media with null");
        int byTitle = compareTitles(title, other.title);
        if (byTitle != 0) {
            return byTitle;
        }
        return Float.compare(other.cost, cost);
    }

    private static int compareTitles(String a, String b) {
        if (a == null || b == null) {
            return (a == b) ? 0 : (a == null ? -1 : 1);   // a null title sorts first
        }
        int ignoringCase = a.compareToIgnoreCase(b);
        return (ignoringCase != 0) ? ignoringCase : a.compareTo(b);
    }
}