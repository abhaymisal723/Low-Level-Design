public class Main {
    public static void main(String[] args) {
        ParticleTypeFactory particleTypeFactory = new ParticleTypeFactory();
        ParticleType electron = particleTypeFactory.getParticleType("blue", 9.11e-31, -1.60e-19);
        ParticleType proton = particleTypeFactory.getParticleType("red", 1.67e-27, 1.60e-19);
        Particle electron1 = new Particle(electron, 1.0, 2.0, 3.0);
        Particle electron2 = new Particle(electron, 4.0, 5.0, 6.0);
        Particle proton1 = new Particle(proton, 7.0, 8.0, 9.0);
        electron1.render();
        electron2.render();
        proton1.render();
    }
}