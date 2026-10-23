import java.util.Objects;

public class DigitalVideoDisc {
    private String title;
    private String category;
    private String director;
    private int    length;
    private float  cost;
    private int    id;

    private static int nbDigitalVideoDiscs;

    public String getTitle()    {return title;}
    public String getCategory() {return category;}
    public String getDirector() {return director;}
    public int    getLength()   {return length;}
    public float  getCost()     {return cost;}
    public int    getId()       {return id;}

    public void setTitle(String title) {
        this.title = title;
    }

    public DigitalVideoDisc(String title) {
        this.title = title;
        this.id = ++nbDigitalVideoDiscs;
    }
    public DigitalVideoDisc(String category, String title, float cost) {
        this(title);
        this.category = category;
        this.cost = cost;
    }
    public DigitalVideoDisc(String director, String category, String title, float cost) {
        this(category, title, cost);
        this.director = director;
    }
    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        this(director, category, title, cost);
        this.length = length;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        DigitalVideoDisc anotherDisc = (DigitalVideoDisc) obj;
        return Objects.equals(title, anotherDisc.title) &&
               Objects.equals(category, anotherDisc.category) &&
               Objects.equals(director, anotherDisc.director) &&
               length == anotherDisc.getLength() &&
               Float.compare(cost, anotherDisc.cost) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, category, director, length, cost);
    }
}
