public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        playlist.addSong("Song 1");
        playlist.addSong("Song 2");
        playlist.addSong("Song 3");
        playlist.addSong("Song 4");
        playlist.addSong("Song 5");
        PlaylistIterator randomIterator = playlist.createIterator("random");
        while (randomIterator.hasNext()) {
            System.out.println(randomIterator.next());
        }
        PlaylistIterator sortedIterator = playlist.createIterator("sorted");
        while (sortedIterator.hasNext()) {
            System.out.println(sortedIterator.next());
        }
    }
}