import java.util.*;

public class Playlist {
    private ArrayList<String> songs;
    public Playlist() {
        songs = new ArrayList<String>();
    }
    public void addSong(String song) {
        songs.add(song);
    }
    public PlaylistIterator createIterator(String type) {
    switch (type) {
        case "random":
            return new RandomPlaylistIterator(songs);
        case "sorted":
            return new SortedPlaylistIterator(songs);
        default:
            return null;
    }   
}
}