package Behavioral.Iterator.MusicPlaylist;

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
