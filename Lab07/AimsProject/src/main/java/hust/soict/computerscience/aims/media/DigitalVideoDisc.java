package hust.soict.computerscience.aims.media;

import hust.soict.computerscience.aims.exception.PlayerException;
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
            getCost()
        );
    }

    @Override
    public String getPlayInfo() throws PlayerException {
        if (getLength() <= 0) {
            throw new PlayerException("ERROR: DVD length is non-positive!");
        }
        return "Playing DVD: " + getTitle() + "\nDVD length: " + getLength();
    }

    @Override
    public void play() throws PlayerException {
        try {
            System.out.println(getPlayInfo());
        } catch (PlayerException e) {
            System.err.println(e.getMessage());
            throw e;
        }
    }
}