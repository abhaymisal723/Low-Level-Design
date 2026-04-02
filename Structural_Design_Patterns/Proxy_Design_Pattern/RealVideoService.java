public class RealVideoService implements VideoServiceInterface {
    @Override
    public void playVideo(String userType, String videoName) {
        System.out.println("Playing video: " + videoName + " for user: " + userType);
    }
}