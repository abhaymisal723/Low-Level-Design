public class ParticleType {
    private final String color;
    private final double mass;
    private final double charge;
    public ParticleType(String color, double mass, double charge) {
        this.color = color;
        this.mass = mass;
        this.charge = charge;
    }
    public void render() {
        System.out.println("ParticleType: " + color + ", Mass: " + mass + ", Charge: " + charge);
    }   
}