package Entities;

import Main.KeyHandler;

public class EntityUtil {
    public void updatePhysics(Entity entity) {
        if (!entity.touchingY && entity.fall <= 9) {
            entity.ySpeed -= entity.gravity;
            entity.y -= (int) Math.round(entity.ySpeed);
        }
        entity.fall++;
        
        if(entity.fall <= 10) {entity.fall = 0;}
        if (entity.touchingY) {
            entity.ySpeed = 0;
            entity.jump = 0;
            entity.y = Math.round((float) entity.y/entity.gp.TileSize) * entity.gp.TileSize;
        }

        if(!entity.leftPressed && !entity.rightPressed) {entity.xAcceleration = entity.xAccelerationDecay;}
        if (entity.upPressed || entity.leftPressed || entity.rightPressed) {
            if (entity.upPressed && entity.jump <= 1 && entity.ySpeed <= 0) {
                entity.jump++;
                entity.ySpeed = 10;
            }
            if (entity.leftPressed) {
                entity.direction = "left";
                if (!entity.touchingX) {entity.xAcceleration = entity.xAccelerationIncrease;}
            }
            if (entity.rightPressed) {
                entity.direction = "right";
                if (!entity.touchingX) {entity.xAcceleration = entity.xAccelerationIncrease;}
            }
            entity.spriteCounter++;
        }

        switch(entity.direction) {
            case "right":
                if(entity.xAcceleration == entity.xAccelerationIncrease) {entity.xSpeed = Math.min(entity.xSpeed + entity.xAcceleration, entity.maxSpeed);}
                else if(entity.xAcceleration == entity.xAccelerationDecay) {entity.xSpeed = Math.max(entity.xSpeed + entity.xAcceleration, 0);}
                break;
            case "left":
                if(entity.xAcceleration == entity.xAccelerationIncrease) {entity.xSpeed = Math.max(entity.xSpeed - entity.xAcceleration, -entity.maxSpeed);}
                else if(entity.xAcceleration == entity.xAccelerationDecay) {entity.xSpeed = Math.min(entity.xSpeed - entity.xAcceleration, 0);}
                break;
        }

        entity.x = Math.toIntExact(Math.round(entity.x + entity.xSpeed));

        if (!entity.downPressed && !entity.upPressed) {entity.upDown = "null";}
        
        if(entity.y >= 500) {
            entity.y = 0;
            entity.ySpeed = 0;
            entity.health = 0;
        }
    }

    public void drawCharacter(Entity entity) {
        if(entity.rolling) {
            
        } else {
            if (entity.spriteCounter > 5) {
                if (entity.spriteNum == 1) {entity.spriteNum = 2;}
                else if (entity.spriteNum == 2) {entity.spriteNum = 3;}
                else if (entity.spriteNum == 3) {entity.spriteNum = 4;}
                else if (entity.spriteNum == 4) {entity.spriteNum = 1;}
                entity.spriteCounter = 0;
            }
            
            switch (entity.direction) {
                case "right":
                    if (entity.spriteNum == 1) {entity.image = entity.right1;}
                    if (entity.spriteNum == 2) {entity.image = entity.right2;}
                    if (entity.spriteNum == 3) {entity.image = entity.right3;}
                    if (entity.spriteNum == 4) {entity.image = entity.right4;}
                    break;
                case "left":
                    if (entity.spriteNum == 1) {entity.image = entity.left1;}
                    if (entity.spriteNum == 2) {entity.image = entity.left2;}
                    if (entity.spriteNum == 3) {entity.image = entity.left3;}
                    if (entity.spriteNum == 4) {entity.image = entity.left4;}
                    break;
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
    }
}
