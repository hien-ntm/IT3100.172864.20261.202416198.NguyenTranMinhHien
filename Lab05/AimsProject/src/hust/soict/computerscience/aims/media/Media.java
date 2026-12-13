package hust.soict.computerscience.aims.media;
import java.util.Objects;
import java.util.Comparator;

public abstract class Media {
    private static int nbMedia = 0;   // class member: how many media have been created
    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();
    
    private int id;
    private String title;
    private String category;
    private float cost;

    public Media(String title) {
        this.id = ++nbMedia;
        this.title = title;
    }

    public Media(String title, String category, float cost) {
        this(title);
        this.category = category;
        this.cost = cost;
    }

    public int getId()          { return id; }
    public String getTitle()    { return title; }
    public String getCategory() { return category; }
    public float getCost()      { return cost; }

    // Kept only for TestPassingParameter (Lab 4 §10)
    public void setTitle(String title) { this.title = title; }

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

    // Two media are equal if they have the same title (Lab 5, Task 15)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Media)) return false;   // also handles null
        Media other = (Media) obj;
        return Objects.equals(title, other.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}