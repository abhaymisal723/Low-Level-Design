import java.util.*;

public class RandomPlaylistIterator implements PlaylistIterator {
    private ArrayList<String> songs;
    private int currentIndex;
    public RandomPlaylistIterator(ArrayList<String> songs) {
        this.songs = songs;
        currentIndex = 0;
    }
    public boolean hasNext() {
        return currentIndex < songs.size();
    }
    public String next() {
        String song = songs.get(currentIndex);
        currentIndex++;
        return song;
    }
}