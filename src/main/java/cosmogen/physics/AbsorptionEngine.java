package cosmogen.physics;

import java.util.List;

public class AbsorptionEngine {

    public static boolean isAbsorbed(
            Particle particle,
            List<CelestialBody> bodies) {

        for (CelestialBody body : bodies) {

            float distanceSquared = particle.getPosition()
                    .distanceSquared(body.getPosition());

            float radius = body.getRadius();

            if (distanceSquared <= radius * radius) {
                return true;
            }
        }

        return false;
    }
}