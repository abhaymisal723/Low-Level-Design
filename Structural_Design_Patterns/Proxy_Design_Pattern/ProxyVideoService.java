import java.util.HashMap;
import java.util.Map;

public class ProxyVideoService implements VideoServiceInterface {
    private RealVideoService realVideoService;
    private Map<String, String> cachedVideos = new HashMap<>();
    private Map<String, Integer> requestCounts = new HashMap<>();
    public ProxyVideoService(RealVideoService realVideoService) {
        this.realVideoService = realVideoService;
    }
    @Override
    public void playVideo(String userType, String videoName) {
        if (cachedVideos.containsKey(videoName)) {
            System.out.println("Playing cached video: " + videoName + " for user: " + userType);
        } else {
            realVideoService.playVideo(userType, videoName);
            cachedVideos.put(videoName, videoName);
        }
    }
}