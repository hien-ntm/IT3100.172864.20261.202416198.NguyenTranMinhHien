package hust.soict.computerscience.aims.media;

import hust.soict.computerscience.aims.exception.PlayerException;
import java.util.ArrayList;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();

    public CompactDisc(String title) {
        super(title);
    }

    public CompactDisc(String title, String category, String artist, String director, float cost) {
        super(title, category, director, cost);
        this.artist = artist;
    }

    public String getArtist() { return artist; }

    public void addTrack(Track track) {
        if (track == null) {
            System.out.println("Cannot add a null track.");
        } else if (tracks.contains(track)) {
            System.out.println("Track \"" + track.getTitle() + "\" is already in the CD.");
        } else {
            tracks.add(track);
            System.out.println("Track \"" + track.getTitle() + "\" has been added.");
        }
    }

    public void removeTrack(Track track) {
        if (tracks.remove(track)) {
            System.out.println("Track \"" + track.getTitle() + "\" has been removed.");
        } else {
            System.out.println("Track not found in the CD.");
        }
    }

    // CD length = sum of its tracks' lengths
    @Override
    public int getLength() {
        int sum = 0;
        for (Track t : tracks) {
            sum += t.getLength();
        }
        return sum;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("CD - %s - %s - %s - %s - %d: %.2f $", 
            getTitle(), getCategory(), artist, getDirector(), getLength(), getCost()));
        for (Track t : tracks) {
            sb.append("\n    ").append(t);
        }
        return sb.toString();
    }

    @Override
    public String getPlayInfo() throws PlayerException {
        if (getLength() <= 0) {
            throw new PlayerException("ERROR: CD length is non-positive!");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Playing CD: ").append(getTitle());
        sb.append("\nCD length: ").append(getLength());
        for (Track t : tracks) {
            sb.append("\n").append(t.getPlayInfo());   // throws if a track cannot be played
        }
        return sb.toString();
    }

    @Override
    public void play() throws PlayerException {
        if (getLength() <= 0) {
            String message = "ERROR: CD length is non-positive!";
            System.err.println(message);
            throw new PlayerException(message);
        }
        System.out.println("Playing CD: " + getTitle());
        System.out.println("CD length: " + getLength());
        for (Track track : tracks) {
            try {
                track.play();
            } catch (PlayerException e) {
                System.err.println("Stopped playing CD \"" + getTitle() + "\": " + e.getMessage());
                throw e;
            }
        }
    }
}