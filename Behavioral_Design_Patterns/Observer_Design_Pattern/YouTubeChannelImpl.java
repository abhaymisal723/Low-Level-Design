import java.util.*;

// import java.util.List;
// import java.util.ArrayList;

public class YouTubeChannelImpl implements YouTubeChannel {
    private List<Subscriber> subscribers;
    public YouTubeChannelImpl() {
        this.subscribers = new ArrayList<>();
    }
    @Override
    public void addSubscriber(Subscriber subscriber) {
        subscribers.add(subscriber);
    }
    @Override
    public void removeSubscriber(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }
    @Override
    public void notifySubscribers(String video) {
        for (Subscriber subscriber : subscribers) {
            subscriber.update(video);
        }
    }
    public void uploadNewVideo(String video) {
        notifySubscribers(video);
    }
}