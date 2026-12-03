package Behavioral.Iterator.MusicPlaylist;

import java.util.Iterator;

public class Playlist implements Iterable<Song> {

    private final Song[] songs;
    private int count = 0;

    public Playlist(int capacity) {
        this.songs = new Song[capacity];
    }

    public void add(Song song) {
        if (count == songs.length) {
            throw new IllegalStateException("Playlist is full!");
        }
        songs[count++] = song;
    }

    @Override
    public Iterator<Song> iterator() {
        return new PlaylistIterator(songs, count);
    }
}
