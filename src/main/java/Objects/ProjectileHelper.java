package Objects;

import Objects.Projectiles.Projectile;

public class ProjectileHelper {
    public static void moveProjectile(int speed, Projectile object) {
        if(object.direction.equals("right")) {
            object.x += speed;
        } else if (object.direction.equals("left")) {
            object.x -= speed;
        }
    }
}
