package hust.soict.computerscience.aims.media;

import hust.soict.computerscience.aims.exception.PlayerException;

public interface Playable {
    // Text describing what is playing; used by the GUIs. Throws if the media cannot be played.
    String getPlayInfo() throws PlayerException;

    // Plays the media on the console. Throws if the media cannot be played.
    void play() throws PlayerException;
}