package Entities;

import java.awt.*;
import java.util.ArrayList;
import java.util.Objects;

public class EntityUtil {

    public void jump(Entity entity) {
        if (entity.jump <= 2) {
            entity.jump++;
            entity.ySpeed = entity.jumpSpeed;
        }
    }

    public void moveLeft(Entity entity) {
        entity.direction = "left";
        if (!entity.touchingX) {entity.xAcceleration = entity.xAccelerationIncrease;}
    }

    public void moveRight(Entity entity) {
        entity.direction = "right";
        if (!entity.touchingX) {entity.xAcceleration = entity.xAccelerationIncrease;}
    }

    public void noMove(Entity entity) {
        entity.xAcceleration = entity.xAccelerationDecay;
    }

    public void updatePhysics(Entity entity) {

        canAttract.attract();
        if (!entity.touchingY && entity.fall <= 9) {
            entity.ySpeed -= entity.gravity;
            entity.y -= (int) Math.round(entity.ySpeed);
        }
        entity.fall++;
        
        if(entity.fall <= 10) {entity.fall = 0;}
        if (entity.touchingY && Objects.equals(entity.upDown, "null")) {
            entity.ySpeed = 0;
            entity.jump = 0;
            entity.y = Math.round((float) entity.y/entity.gp.TileSize) * entity.gp.TileSize;
        }
        if(!entity.touchingX) {
            switch (entity.direction) {
                case "right" -> {
                    if (entity.xAcceleration == entity.xAccelerationIncrease) {
                        entity.xSpeed = Math.min(entity.xSpeed + entity.xAcceleration, entity.maxSpeed);
                    } else if (entity.xAcceleration == entity.xAccelerationDecay) {
                        entity.xSpeed = Math.max(entity.xSpeed + entity.xAcceleration, 0);
                    }
                }
                case "left" -> {
                    if (entity.xAcceleration == entity.xAccelerationIncrease) {
                        entity.xSpeed = Math.max(entity.xSpeed - entity.xAcceleration, -entity.maxSpeed);
                    } else if (entity.xAcceleration == entity.xAccelerationDecay) {
                        entity.xSpeed = Math.min(entity.xSpeed - entity.xAcceleration, 0);
                    }
                }
            }
        } else {entity.xSpeed = 0;}

        entity.x = entity.x + entity.xSpeed;

        
        if(entity.y >= 500) {
            entity.y = 0;
            entity.ySpeed = 0;
            entity.health = 0;
        }
    }

    public void drawCharacter(Entity entity) {
            if (entity.spriteCounter > (10 - Math.abs(entity.xSpeed))) {
                entity.spriteNum++;
                if(entity.spriteNum > 4) {entity.spriteNum = 1;}
                entity.spriteCounter = 0;
            }
            
            switch (entity.direction) {
                case "right" -> {
                    if (entity.spriteNum == 1) {entity.image = entity.right1;}
                    if (entity.spriteNum == 2) {entity.image = entity.right2;}
                    if (entity.spriteNum == 3) {entity.image = entity.right3;}
                    if (entity.spriteNum == 4) {entity.image = entity.right4;}
                }
                case "left" -> {
                    if (entity.spriteNum == 1) {entity.image = entity.left1;}
                    if (entity.spriteNum == 2) {entity.image = entity.left2;}
                    if (entity.spriteNum == 3) {entity.image = entity.left3;}
                    if (entity.spriteNum == 4) {entity.image = entity.left4;}
                }
            }
            if (entity.ySpeed > 0.5) {entity.upDown = "up";}
            else if(entity.ySpeed < -0.5) {entity.upDown = "down";}
            else {entity.upDown = "null";}

            if (entity.ySpeed > 2) {
                if (entity.direction.equals("right")) {entity.image = entity.upRight;}
                if (entity.direction.equals("left")) {entity.image = entity.upLeft;}
            }
            if (entity.ySpeed < -2) {
                if (entity.direction.equals("right")) {entity.image = entity.downRight;}
                if (entity.direction.equals("left")) {entity.image = entity.downLeft;}
            }
    }

    public static ArrayList<Entity> collided(double x, double y, Rectangle hitbox) {
        ArrayList<Entity> collidedEntities = new ArrayList<>();
        double xLeft = x + hitbox.x;
        double xRight = x + hitbox.x + hitbox.width;
        double yBottom = y + hitbox.y + hitbox.height;
        double yTop = y + hitbox.y;

        for(Entity entity : EntityManager.Entities) {
            double xLeft2 = entity.solidArea.x + entity.x;
            double xRight2 = entity.x + entity.solidArea.x + entity.solidArea.width;
            double yBottom2 = entity.y + entity.solidArea.y + entity.solidArea.height;
            double yTop2 = entity.y + entity.solidArea.y;
            if(xRight2 >= xLeft && xLeft2 <= xRight && yBottom2 >= yTop && yTop2 <= yBottom) {collidedEntities.add(entity);}
        }
        return collidedEntities;
    }
}
