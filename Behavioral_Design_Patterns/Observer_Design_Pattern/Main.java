public class Main {
    public static void main(String[] args) {
        YouTubeChannelImpl channel = new YouTubeChannelImpl();
        YouTubeSubscriber alice = new YouTubeSubscriber("alice");
        YouTubeSubscriber bob = new YouTubeSubscriber("bob");
        EmailSubscriber aliceEmail = new EmailSubscriber("aliceEmail");
        EmailSubscriber bobEmail = new EmailSubscriber("bobEmail");

        channel.addSubscriber(alice);
        channel.addSubscriber(bob);
        channel.addSubscriber(aliceEmail);
        channel.addSubscriber(bobEmail);
        channel.uploadNewVideo("DSA Course");

        channel.removeSubscriber(alice);
        channel.uploadNewVideo("LLD Course");
    }
}