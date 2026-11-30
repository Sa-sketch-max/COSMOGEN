package cosmogen.physics;

import org.joml.Vector3f;

import java.util.List;

public class CollisionEngine {
     public static void resolveCollisions(List<CelestialBody> bodies) {
         for(int i = 0; i < bodies.size(); i++) {
             CelestialBody a = bodies.get(i);

             for(int j = i+1; j < bodies.size(); j++){
                 CelestialBody b = bodies.get(j);

                 float distanceSquared =
                         a.getPosition().distanceSquared(
                                 b.getPosition());

                 float combinedRadius =
                         a.getRadius() + b.getRadius();

                 if(distanceSquared <= combinedRadius*combinedRadius){
                     CelestialBody merge = merge(a,b);

                     bodies.set(i,merge);
                     bodies.remove(j);

                     a = merge;
                     j--;
                 }
             }
         }
     }

     private static CelestialBody merge(CelestialBody a, CelestialBody b){
         float m1 = a.getMass();
         float m2 = b.getMass();

         float totalMass = m1 + m2;

         Vector3f position = new Vector3f(a.getPosition())
                 .mul(m1)
                 .add(new Vector3f(b.getPosition()).mul(m2))
                 .div(totalMass);

         Vector3f velocity = new Vector3f(a.getVelocity())
                 .mul(m1)
                 .add(new Vector3f(b.getVelocity()).mul(m2))
                 .div(totalMass);

         float radius = (float) Math.cbrt(
                 Math.pow(a.getRadius(), 3)
                 + Math.pow(b.getRadius(), 3)
         );
         CelestialBody dominant = m1 >= m2 ? a : b;

         Vector3f color = new Vector3f(dominant.getColor());

         System.out.println("Collision detected! Merged mass: " + totalMass);

         return new CelestialBody(
                 dominant.getType(),
                 position,
                 velocity,
                 color,
                 totalMass,
                 radius
         );

     }
}
