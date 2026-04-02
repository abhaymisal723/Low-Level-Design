import java.util.HashMap;
import java.util.Map;

public class ParticleTypeFactory {
    private Map<String, ParticleType> particleTypes = new HashMap<>();
    public ParticleType getParticleType(String color, double mass, double charge) {
        String key = color + "," + mass + "," + charge;
        if (particleTypes.containsKey(key)) {
            return particleTypes.get(key);
        } else {
            ParticleType particleType = new ParticleType(color, mass, charge);
            particleTypes.put(key, particleType);
            return particleType;
        }
    }
}