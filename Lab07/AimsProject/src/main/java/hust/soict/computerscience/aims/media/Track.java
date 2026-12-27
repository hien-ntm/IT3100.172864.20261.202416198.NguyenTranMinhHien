package hust.soict.computerscience.aims.media;

import hust.soict.computerscience.aims.exception.PlayerException;
import java.util.Objects;

public class Track implements Playable {
    private String title;
    private int length;

    public Track(String title, int length) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Track title must not be blank");
        }
        if (length < 0) {
            throw new IllegalArgumentException("Track length must not be negative: " + length);
        }
        this.title = title;
        this.length = length;
    }

    public String getTitle() { return title; }
    public int getLength()   { return length; }

    @Override
    public String toString() {
        return "Track - " + title + " - " + length;
    }

    @Override
    public String getPlayInfo() throws PlayerException {
        if (length <= 0) {
            throw new PlayerException("ERROR: Track length is non-positive!");
        }
        return "Playing track: " + title + "\nTrack length: " + length;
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

    // Two tracks are equal if title and length are equal
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Track)) return false;
        Track other = (Track) obj;
        return length == other.length && Objects.equals(title, other.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, length);
    }
}