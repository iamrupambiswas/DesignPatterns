package Behavioral.Iterator.MusicPlaylist;

import java.util.Iterator;
import java.util.NoSuchElementException;

class PlaylistIterator implements Iterator<Song> {

    private final Song[] songs;
    private final int count;
    private int position = 0;

    PlaylistIterator(Song[] songs, int count) {
        this.songs = songs;
        this.count = count;
    }

    @Override
    public boolean hasNext() {
        return position < count;
    }

    @Override
    public Song next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return songs[position++];
    }
}
