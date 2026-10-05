package Main;

import Entities.Entity;

public class CollisionChecker {
    GamePanel gp;
    public CollisionChecker(GamePanel gp) {
        this.gp = gp;
    }
    public void checkTile(Entity entity) {

        int entityLeftX = (int) (entity.x + entity.solidArea.x);
        int entityRightX = (int) (entity.x + entity.solidArea.x + entity.solidArea.width);
        int entityTopY = (int) (entity.y + entity.solidArea.y);
        int entityBottomY = (int) (entity.y + entity.solidArea.y + entity.solidArea.height);

        int entityLeftCol = entityLeftX/gp.TileSize;
        int entityRightCol = entityRightX/gp.TileSize;
        int entityTopRow = entityTopY/gp.TileSize;
        int entityBottomRow = entityBottomY/gp.TileSize;

        int tileNum1, tileNum2;
        if ((int) ((entityLeftX - 5) / gp.TileSize) >= 0 && (int) ((entityRightX + 5) / gp.TileSize) < gp.maxScreenCol && entityBottomRow < gp.maxScreenRow && entityTopRow > 0) {
            switch (entity.direction) {
                case "left":
                    entityLeftCol = (int) ((entityLeftX - entity.xSpeed) / gp.TileSize);
                    tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityTopRow];
                    tileNum2 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                    entity.touchingX = gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision;
                    break;
                case "right":
                    entityRightCol = (int) ((entityRightX + entity.xSpeed) / gp.TileSize);
                    tileNum1 = 0;
                    tileNum2 = 0;
                    if(entityRightCol < gp.maxScreenCol) {
                        tileNum1 = gp.tileM.mapTileNum[entityRightCol][entityTopRow];
                        tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                    }
                    if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
                        entity.touchingX = true;
                    } else {
                        entity.touchingX = false;
                    }
                    break;
            }
            switch (entity.upDown) {
                case "up":
                    entityTopRow = Math.toIntExact((entityTopY - Math.round(entity.ySpeed)) / gp.TileSize);
                    tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityTopRow];
                    tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityTopRow];
                    if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
                        entity.touchingY = true;
                        entity.ySpeed = 0;
                    } else {entity.touchingY = false;}
                    break;
                case "down", "null":
                    entityBottomRow = (entityBottomY + 36) / gp.TileSize;
                    if (entityBottomRow < gp.maxScreenRow) {
                        tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
                        tileNum2 = gp.tileM.mapTileNum[entityRightCol][entityBottomRow];
                        if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
                            entity.touchingY = true;
                            entity.ySpeed = 0;
                            double friction = 0;
                            switch(entity.direction) {
                                case "right":
                                    friction = gp.tileM.tile[tileNum2].friction * (1 - gp.tileM.tile[tileNum2].slipperiness);
                                    entity.xAccelerationIncrease = entity.baseAcceleration * (0.5 + 0.5 * gp.tileM.tile[tileNum2].slipperiness) / entity.inertia;
                                    break;
                                case "left":
                                    friction = gp.tileM.tile[tileNum1].friction * (1 - gp.tileM.tile[tileNum1].slipperiness);
                                    entity.xAccelerationIncrease = entity.baseAcceleration * (0.5 + 0.5 * gp.tileM.tile[tileNum1].slipperiness) / entity.inertia;
                                    break;
                            }
                            entity.xAccelerationDecay = - friction / entity.inertia;
                        } else {
                            entity.touchingY = false;
                            entity.xAccelerationDecay = -entity.baseAcceleration;
                            entity.xAccelerationIncrease = entity.baseAcceleration;
                        }
                        break;
                    }
            }
        }

    }
}
