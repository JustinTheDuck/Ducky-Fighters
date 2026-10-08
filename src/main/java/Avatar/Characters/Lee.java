package Avatar.Characters;

import Avatar.Avatar;
import Constants.CharacterAttributes;
import Entities.Player.Player;
import Main.GamePanel;
import Objects.AssetLoader;
import Objects.Projectiles.HongaTonga;
import Objects.Projectiles.ProjectileManager;
import Objects.Projectiles.WorldClock;
import Tile.Domains.DomainExpansion;
import Tile.Domains.LeeDomain;

public class Lee extends Avatar {
    GamePanel gp;

    boolean ultimateActivated;
    int ultimateDecrement;

    //Buffs
    final int healAmount = 100;
    final int newMaxSpeed = 7;
    final double newAcceleration = 0.3;

    public Lee(GamePanel gp) {
        AssetLoader.loadHongaTongaImages();
        AssetLoader.loadWorldClockImages();
        this.gp = gp;
        this.name = "Lee";
        this.specialCOOLDOWN = CharacterAttributes.leeSpecialCOOLDOWN;
        this.maxHealth = CharacterAttributes.leeHealth;
        this.maxSpeed = CharacterAttributes.leeSpeed;
        this.ultimateDELAY = CharacterAttributes.leeUltimateDelay;
    }

    @Override
    public void updateSpecial(Player player) {
        if(player.attackOnePressed && !player.alive && player.specialCOOLDOWN <= player.specialCOUNTER) {
            ProjectileManager.attacks.add(new HongaTonga((int) player.x, (int) player.y, player.direction, player.playerNumber, gp));
            player.specialCOUNTER = 0;
            player.alive = true;
        }
        if(player.attackTwoPressed && !player.alive && player.specialCOOLDOWN <= player.specialCOUNTER) {
            ProjectileManager.attacks.add(new WorldClock((int) player.x, (int) player.y, player.direction, player.playerNumber, gp));
            player.specialCOUNTER = 0;
            player.alive = true;
        }
    }

    @Override
    public void updateBasic(Player player) {

    }

    @Override
    public void updateUltimate(Player player) {
        if(!ultimateActivated && player.ultimatePressed && player.ultimateProgress == 100) {
            ultimateActivated = true;
            DomainExpansion.expandDomain(player);
            LeeDomain.randomPhysics();
            player.maxSpeed = newMaxSpeed;
            player.health += healAmount;
            player.baseAcceleration = newAcceleration;
            player.ultimateCounting = false;
        }

        if(ultimateActivated) {
            DomainExpansion.domainState();
            ultimateDecrement++;
            if(ultimateDecrement >= 5) {
                player.ultimateProgress--;
                ultimateDecrement = 0;
                if (player.ultimateProgress == 0) {
                    LeeDomain.resetPhysics();
                    DomainExpansion.endDomain();
                    player.ultimateCounting = true;
                    player.maxSpeed = player.avatar.maxSpeed;
                    player.baseAcceleration = CharacterAttributes.baseAcceleration;
                    ultimateActivated = false;
                }
            }
        }
    }
}
