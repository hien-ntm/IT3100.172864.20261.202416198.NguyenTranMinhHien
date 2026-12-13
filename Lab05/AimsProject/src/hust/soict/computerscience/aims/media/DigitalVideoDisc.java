package hust.soict.computerscience.aims.media;
import java.util.Objects;

public class DigitalVideoDisc extends Disc implements Playable {

    public DigitalVideoDisc(String title) {
        super(title);
    }
    public DigitalVideoDisc(String category, String title, float cost) {
        super(title, category, cost);
    }
    public DigitalVideoDisc(String director, String category, String title, float cost) {
        super(title, category, director, cost);
    }
    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        super(title, category, director, length, cost);
    }

    @Override
    public String toString() {
        return String.format("DVD - %s - %s - %s - %d: %.2f $",
                Objects.toString(getTitle(), "N/A"),
                Objects.toString(getCategory(), "N/A"),
                Objects.toString(getDirector(), "N/A"),
                getLength(),
                getCost());
    }

    @Override
    public void play() {
        if (getLength() <= 0) {
            System.out.println("DVD \"" + getTitle() + "\" cannot be played.");
            return;
        }
        System.out.println("Playing DVD: " + getTitle());
        System.out.println("DVD length: " + getLength());
    }
}