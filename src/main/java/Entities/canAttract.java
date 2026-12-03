package Entities;

import java.util.ArrayList;

public interface canAttract {

    ArrayList<Entity> attractingEntities = new ArrayList<>();


    static void attract(){
        for( Entity entity : EntityManager.Entities){
            for( Entity attractor : attractingEntities){
                double dx = attractor.x - entity.x;
                double dy = attractor.y - entity.y;
                double angle = Math.atan2(dy, dx);
                double distance = Math.hypot(dx, dy);
                if( distance > 0 ){
                    double force = 1000*(entity.inertia + attractor.inertia ) / distance / distance;
                    double forceX = force*Math.cos(angle);
                    double forceY = force*Math.sin(angle);

                    entity.x += forceX;
                    entity.y += forceY;
                }
            }

        }
    }
}
