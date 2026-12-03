# Iterator

> **In one line:** visit items one by one without knowing how they are stored.

## Real-life story
You press "next" in a music app. You do not care how the app stores the songs.

## The problem
```java
for (int i = 0; i < playlist.count; i++) {
    play(playlist.songs[i]); // caller knows it is an array
}
```
If the array becomes a list, every caller must change.

## The fix
| Role | In your code |
|---|---|
| Collection | `Playlist` |
| Iterator | `PlaylistIterator` |

## Code
```java
// Song.java
public class Song {

    final String title;

    public Song(String title) {
        this.title = title;
    }
}

// Playlist.java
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

// PlaylistIterator.java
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

// Main.java
public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist(10);
        playlist.add(new Song("Kesariya"));
        playlist.add(new Song("Believer"));
        playlist.add(new Song("Perfect"));

        for (Song song : playlist) {
            System.out.println("Playing: " + song.title);
        }
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Behavioral/Iterator/MusicPlaylist/*.java && java -cp /tmp/dp Behavioral.Iterator.MusicPlaylist.Main
```
Output:
```text
Playing: Kesariya
Playing: Believer
Playing: Perfect
```

The for-each loop works because `Playlist` is `Iterable`.

## In Java and Spring
- Java: every `Collection` has an iterator.
- Spring Data: `Page` and `Slice` can be used in a for-each loop.

## When to use it
- **Use it** for your own collection, or several ways to walk through data.
- **Avoid it** when a normal `List` already does the job.

## Remember
- `Iterable` gives you an iterator. `Iterator` keeps the current place.
- Each loop gets a **new** iterator, so two loops do not disturb each other.
- `next()` with nothing left must throw `NoSuchElementException`.

## Interview questions
**`Iterable` or `Iterator`?** `Iterable` is the thing you can walk through. `Iterator` does the walking.

**Fail-fast or weakly consistent?** Fail-fast iterators, such as `ArrayList`'s, try to detect changes and throw `ConcurrentModificationException`. `ConcurrentHashMap`'s are weakly consistent: they do not throw this and may or may not show new changes.

**How do you safely remove while looping?** Use `iterator.remove()` or `list.removeIf(...)`.
