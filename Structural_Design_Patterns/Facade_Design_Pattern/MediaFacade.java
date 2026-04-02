public class MediaFacade {
    private MusicPlayer musicPlayer;
    private ImageViewer imageViewer;
    private VideoPlayer videoPlayer;
    public MediaFacade() {
        musicPlayer = new MusicPlayer();
        imageViewer = new ImageViewer();
        videoPlayer = new VideoPlayer();
    }
    public void performAction(String action) {
        switch (action) {
            case "playMusic":
                musicPlayer.initializeAudioDrivers();
                musicPlayer.decodeAudio();
                musicPlayer.startPlayback();
                break;
            case "playVideo":
                videoPlayer.initializeVideoDrivers();
                videoPlayer.decodeVideo();
                videoPlayer.displayVideo();
                break;
            case "showImage":
                imageViewer.initializeImageDrivers();
                imageViewer.decodeImage();
                imageViewer.displayImage();
                break;
            default:
                System.out.println("Invalid action");
                break;
        }
    }
}