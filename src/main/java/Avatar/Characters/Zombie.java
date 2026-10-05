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
import Objects.Projectiles.Fart;
import Objects.Projectiles.ProjectileManager;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;


public class Zombie extends Avatar {
    GamePanel gp;

    public static BufferedImage basicLeft, basicRight, basicLeftJump, basicLeftDown, basicRightJump, basicRightDown;
    public static BufferedImage ultimate;

    boolean basicActivated;
    boolean basicHit = false;
    int basicCounter = 0;
    final int life = 30;
    Rectangle BasicHitbox = new Rectangle(16, 16, 16, 16);

    boolean ultActivated;
    int bottomRow, leftColumn, rightColumn;
    Rectangle AppleHitbox = new Rectangle(0, 0, 48, 48);
    int ultX, ultY;
    int ySpeed = 6;
    int tileNum1, tileNum2;
    int PoisonDAMAGE = 0;
    int poisonCounter;

    public Zombie(GamePanel gp) {
        this.gp = gp;
        this.name = "Zombie";
        this.maxSpeed = CharacterAttributes.zombieSpeed;
        this.inertia = CharacterAttributes.zombieInertia;
        this.maxHealth = CharacterAttributes.zombieHealth;
        basicCOOLDOWN = CharacterAttributes.zombieBasicCooldown;
        specialCOOLDOWN = CharacterAttributes.zombieSpecialCOOLDOWN;
        ultimateDELAY = CharacterAttributes.zombieUltimateDelay;
        PoisonDAMAGE = 0;
        getImages();
        AssetLoader.loadFartImages();
    }

    public void updateHitbox() {
        //Tile locations of the apple for player 1
        leftColumn = ultX/gp.TileSize;
        rightColumn = (ultX + AppleHitbox.width)/gp.TileSize;
        bottomRow = (ultY + ySpeed)/gp.TileSize;
    }

    public static void getImages() {
        basicLeft = getImage("Zombie/basic_attack/Zombie_PunchLeft");
        basicLeftDown = getImage("Zombie/basic_attack/Zombie_PunchLeftDown");
        basicLeftJump = getImage("Zombie/basic_attack/Zombie_PunchLeftJump");
        basicRight = getImage("Zombie/basic_attack/Zombie_PunchRight");
        basicRightDown = getImage("Zombie/basic_attack/Zombie_PunchRightDown");
        basicRightJump = getImage("Zombie/basic_attack/Zombie_PunchRightJump");
        ultimate = getImage("Zombie/ultimate/Apple");
    }

    public int calculateDamage(Entity entity, Player player) {
        int dx = (int) Math.max(0, Math.max(entity.x + entity.solidArea.x - player.x - player.solidArea.x - player.solidArea.width, entity.x + entity.solidArea.x + entity.solidArea.width - player.x - player.solidArea.x));

        int dy = (int) Math.max(0, Math.max(entity.y + entity.solidArea.y - player.y - player.solidArea.y - player.solidArea.height, entity.y + entity.solidArea.y + entity.solidArea.height - player.y - player.solidArea.y));

        int distance = (int) Math.sqrt(dx * dx + dy * dy);
        int damage = (100 - distance);
        if(damage <= 0)  {damage = 0;}
        return damage;
    }
    
    @Override
    public void updateBasic(Player player) {
        if(player.basicCOUNTER >= player.basicCOOLDOWN && player.basicPressed) {basicActivated = true; player.basicCOUNTER = 0; basicHit = false;}
        if(basicActivated) {
            ArrayList<Entity> collidedEntities = EntityUtil.collided(player.x, player.y, BasicHitbox);
            basicCounter++;
            if (life <= basicCounter) {player.basicCOUNTER = 0; basicActivated = false; basicCounter = 0; basicHit = false;}
            if(!collidedEntities.isEmpty() && !basicHit) {
                for(Entity entity : collidedEntities) {
                    if(entity.playerNumber != player.playerNumber) {
                        basicHit = true;
                        entity.health -= Damage.zombiePunchDamage;
                        break;
                    }
                }
            }
        }
    }

    @Override
    public void updateSpecial(Player player) {
        if (player.attackOnePressed && !player.alive && player.specialCOOLDOWN <= player.specialCOUNTER) {
            if(player.direction.equals("right")) {ProjectileManager.attacks.add(new Fart((int) player.x, (int) (player.y - 50), player.direction, player.playerNumber, gp));}
            if(player.direction.equals("left")) {ProjectileManager.attacks.add(new Fart((int) (player.x - 60), (int) (player.y - 50), player.direction, player.playerNumber, gp));}
            gp.sound.playSFX("fart");
            player.specialCOUNTER = 0;
            player.alive = true;
        }
    }

    @Override
    public void updateUltimate(Player player) {
        updateHitbox();
        if(player.ultimateProgress == 100 && player.ultimatePressed & !ultActivated) {
            ultX = (int) player.x; ultY = 0; player.ultimateProgress = 0; ultActivated = true;
        }
        if(ultActivated) {
            ultY += ySpeed;
            tileNum1 = gp.tileM.mapTileNum[leftColumn][bottomRow]; tileNum2 = gp.tileM.mapTileNum[rightColumn][bottomRow];
            if(gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
                for(Entity entity : EntityManager.Entities) {
                    if(entity.playerNumber != player.playerNumber) {
                        entity.health -= calculateDamage(entity, player);
                    }
                }
                PoisonDAMAGE += Damage.poisonDamage;
                ultActivated = false;
            }
        }

        poisonCounter++;
        if(poisonCounter >= 10) {
            poisonCounter = 0;
            for(Entity entity : EntityManager.Entities) {
                if(entity.playerNumber != player.playerNumber) {
                    entity.health -= PoisonDAMAGE;
                }
            }
        }
    }
    
    @Override
    public void draw(Player player, Graphics2D g2) {
        if(basicActivated) {
            if(player.direction.equals("left") && player.upDown.equals("up")) {g2.drawImage(basicLeftJump, (int) Math.round(player.x), (int) Math.round(player.y), gp.TileSize, gp.TileSize, null);}
            if(player.direction.equals("left") && player.upDown.equals("null")) {g2.drawImage(basicLeft, (int) Math.round(player.x), (int) Math.round(player.y), gp.TileSize, gp.TileSize, null);}
            if(player.direction.equals("left") && player.upDown.equals("down")) {g2.drawImage(basicLeftDown, (int) Math.round(player.x), (int) Math.round(player.y), gp.TileSize, gp.TileSize, null);}
            if(player.direction.equals("right") && player.upDown.equals("up")) {g2.drawImage(basicRightJump, (int) Math.round(player.x), (int) Math.round(player.y), gp.TileSize, gp.TileSize, null);}
            if(player.direction.equals("right") && player.upDown.equals("null")) {g2.drawImage(basicRight, (int) Math.round(player.x), (int) Math.round(player.y), gp.TileSize, gp.TileSize, null);}
            if(player.direction.equals("right") && player.upDown.equals("down")) {g2.drawImage(basicRightDown, (int) Math.round(player.x), (int) Math.round(player.y), gp.TileSize, gp.TileSize, null);}
        }
        if(ultActivated) {g2.drawImage(ultimate, ultX, ultY, gp.TileSize, gp.TileSize, null);}
    }
}