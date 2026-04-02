public class Main {
    public static void main(String[] args) {
        VideoServiceInterface videoService = new ProxyVideoService(new RealVideoService());
        videoService.playVideo("premium1", "video1");
        videoService.playVideo("premium2", "video1");
        videoService.playVideo("free1", "video2");
    }
}