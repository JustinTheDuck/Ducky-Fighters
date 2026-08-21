package Avatar.Characters;

import Avatar.Avatar;
import Constants.CharacterAttributes;
import Entities.Player.Player;
import Main.GamePanel;
import Tile.Domains.CalculusDomain;
import Tile.Domains.DomainExpansion;
import Tile.Domains.LeeDomain;

public class Lee extends Avatar {
    GamePanel gp;

    boolean ultimateActivated;
    int ultimateDecrement;

    //About 1%
    final int healAmount = 100;

    //10% extra damage?
    final double buff = 1.1;

    public Lee(GamePanel gp) {
        this.gp = gp;
        this.name = "Lee";
        this.maxHealth = CharacterAttributes.leeHealth;
        this.maxSpeed = CharacterAttributes.leeSpeed;
        this.ultimateDELAY = CharacterAttributes.leeUltimateDelay;
    }

    @Override
    public void updateSpecial(Player player) {}

    @Override
    public void updateBasic(Player player) {}

    @Override
    public void updateUltimate(Player player) {
        if(!ultimateActivated && player.ultimatePressed && player.ultimateProgress == 100) {
            ultimateActivated = true;
            DomainExpansion.expandDomain(player);
            LeeDomain.randomPhysics();
            player.health += healAmount;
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
                    ultimateActivated = false;
                }
            }
        }
    }
}
