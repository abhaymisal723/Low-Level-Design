public class Particle {
    private final ParticleType particleType;
    private final double x;
    private final double y;
    private final double z;
    public Particle(ParticleType particleType, double x, double y, double z) {
        this.particleType = particleType;
        this.x = x;
        this.y = y;
        this.z = z;
    }
    public void render() {
        particleType.render();
        System.out.println("Position: (" + x + ", " + y + ", " + z + ")");
    }
}