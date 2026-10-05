package Avatar.Characters;

import Avatar.Avatar;
import Constants.CharacterAttributes;
import Constants.Damage;
import Entities.Entity;
import Entities.EntityManager;
import Entities.EntityUtil;
import Entities.Player.Player;
import Main.GamePanel;
import Objects.AssetLoader;
import Objects.Projectiles.Fireball;
import Objects.Projectiles.ProjectileManager;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import static java.lang.Math.*;

public class Duck extends Avatar {
    GamePanel gp;
    int spriteNum;
    int spriteCounter;

    int basicCounter;
    boolean ultActivated, basicActivated;
    boolean basicHit = false;
    final int life = 30;
    Rectangle basicHitbox = new Rectangle(16, 16, 16, 16);
    int xOffset;
    public BufferedImage basicLeft, basicRight;

    public BufferedImage ultimate_1, ultimate_2, ultimate_3, ultimate_4, ultimate;
    int damage, maxYSpeed, maxYSpeed2;

    public Duck(GamePanel gp) {
        this.gp = gp;
        this.name = "Duck";
        this.maxHealth = CharacterAttributes.duckHealth;
        this.inertia = CharacterAttributes.duckInertia;
        this.maxSpeed = CharacterAttributes.duckSpeed;
        basicCOOLDOWN = CharacterAttributes.duckBasicCooldown;
        specialCOOLDOWN = CharacterAttributes.duckSpecialCOOLDOWN;
        ultimateDELAY = CharacterAttributes.duckUltimateDelay;
        AssetLoader.loadFireballImages();
        getImages();
    }

    public void getImages() {
        basicLeft = getImage("Duck/basic_attack/Duck_LeftPunch");
        basicRight = getImage("Duck/basic_attack/Duck_RightPunch");
        ultimate_1 = getImage("Duck/ultimate/Duck_Ultimate1");
        ultimate_2 = getImage("Duck/ultimate/Duck_Ultimate2");
        ultimate_3 = getImage("Duck/ultimate/Duck_Ultimate3");
        ultimate_4 = getImage("Duck/ultimate/Duck_Ultimate4");
    }

    public void updateHitbox(Player player) {
        if(player.direction.equals("left")) {xOffset = -15;}
        if(player.direction.equals("right")) {xOffset = 20;}
    }

    public void updateSpecial(Player player) {
        if(player.attackOnePressed && !player.alive && player.specialCOOLDOWN <= player.specialCOUNTER) {
            ProjectileManager.attacks.add(new Fireball((int) player.x, (int) player.y, player.direction, player.playerNumber, gp));
            player.specialCOUNTER = 0;
            player.alive = true;
            gp.sound.playSFX("fireball");
        }
    }

    @Override
    public void updateBasic(Player player) {
        updateHitbox(player);
        if(player.basicCOUNTER >= player.basicCOOLDOWN && player.basicPressed) {basicActivated = true; player.basicCOUNTER = 0; basicHit = false;}
        if(basicActivated) {
            ArrayList<Entity> collidedEntities = EntityUtil.collided(player.x + xOffset, player.y, basicHitbox);
            basicCounter++;
            if (life <= basicCounter) {player.basicCOUNTER = 0; basicActivated = false; basicCounter = 0; basicHit = false;}
            if(!collidedEntities.isEmpty() && !basicHit) {
                for(Entity entity : collidedEntities) {
                    if(entity.playerNumber != player.playerNumber) {
                        entity.health -= Damage.duckPunchDamage;
                        basicHit = true;
                        break;
                    }
                }
            }
        }
    }

    @Override
    public void updateUltimate(Player player) {
        if(player.ultimateProgress == 100 && player.ultimatePressed & !ultActivated) {
            ultActivated = true;
            player.ySpeed = -6; player.jump = 2; maxYSpeed = 0;
        }
        if(ultActivated) {
            if(spriteCounter >= 5) {
                spriteNum++;
            }
            if(player.ySpeed < maxYSpeed) {maxYSpeed = (int) player.ySpeed;}
            if(player.ySpeed == 0 || player.touchingY) {
                ultActivated = false; player.ultimateProgress = 0;
                for(Entity entity : EntityManager.Entities) {
                    entity.health -= calculateDamage(entity, player);
                }
            }
        }
    }

    public int calculateDamage(Entity entity, Player player) {
        int dx = (int) Math.max(0, Math.max(entity.x + entity.solidArea.x - player.x - player.solidArea.x - player.solidArea.width, entity.x + entity.solidArea.x + entity.solidArea.width - player.x - player.solidArea.x));

        int dy = (int) Math.max(0, Math.max(entity.y + entity.solidArea.y - player.y - player.solidArea.y - player.solidArea.height, entity.y + entity.solidArea.y + entity.solidArea.height - player.y - player.solidArea.y));

        int distance = (int) Math.sqrt(dx * dx + dy * dy);
        damage = (100 - distance) * abs(maxYSpeed2)/10;
        if(damage <= 0)  {damage = 0;}
        return damage;
    }

    @Override
    public void draw(Player player, Graphics2D g2) {
        //Animation pictures
        if(spriteNum % 4 == 0) {ultimate = ultimate_1;}
        if(spriteNum % 4 == 1) {ultimate = ultimate_2;}
        if(spriteNum % 4 == 2) {ultimate = ultimate_3;}
        if(spriteNum % 4 == 3) {ultimate = ultimate_4;}
        if(basicActivated && player.direction.equals("left")){g2.drawImage(basicLeft, (int) Math.round(player.x - 10), (int) Math.round(player.y), gp.TileSize + 5, gp.TileSize + 5, null);}
        if(basicActivated && player.direction.equals("right")){g2.drawImage(basicRight, (int) Math.round(player.x + 10), (int) Math.round(player.y), gp.TileSize + 5, gp.TileSize + 5, null);}
        if(ultActivated){g2.drawImage(ultimate, (int) Math.round(player.x), (int) Math.round(player.y), gp.TileSize + 10, gp.TileSize + 5, null);}
    }
}
