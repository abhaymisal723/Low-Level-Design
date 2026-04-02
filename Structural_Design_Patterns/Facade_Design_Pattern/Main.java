public class Main {
    public static void main(String[] args) {
        MediaFacade mediaFacade = new MediaFacade();
        mediaFacade.performAction("playMusic");
        mediaFacade.performAction("playVideo");
        mediaFacade.performAction("showImage");
    }
}