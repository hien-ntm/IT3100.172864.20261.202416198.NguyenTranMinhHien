package hust.soict.computerscience.aims.media;

public interface Playable {
    String getPlayInfo();

    default void play() {
        System.out.println(getPlayInfo());
    }
}