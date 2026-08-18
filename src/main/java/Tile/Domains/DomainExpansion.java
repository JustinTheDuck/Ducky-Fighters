package Tile.Domains;

import Avatar.Characters.Calculus;
import Avatar.Data.LastPlayerData;
import Entities.Entity;
import Entities.EntityManager;
import Entities.Player.Player;
import Tile.TileManager;

import java.util.ArrayList;

import static Avatar.Avatar.getImage;

public class DomainExpansion {
    static Domain[] dE = new Domain[2];
    static ArrayList<LastPlayerData> lastPlayerData = new ArrayList<>();

    public static void initDomains() {
        dE[0] = new Domain();
        dE[0].avatar = "Math";
        dE[0].image = getImage("Math/ultimate/DomainExpansion");
        dE[1] = new Domain();
        dE[1].avatar = "Lee";
        dE[1].image = null;
    }

    public static void expandDomain(Player player) {
        for (Domain domain : dE) {
            if (domain.avatar.equals(player.avatar.name)) {
                player.gp.tileM.domainExpansionImage = domain.image;
                TileManager.domainExpansion = true;
                break;
            }
        }
        for(Entity entity : EntityManager.Entities) {
            if(entity.playerNumber != player.playerNumber) {
                LastPlayerData playerData = new LastPlayerData();
                playerData.x = entity.x;
                playerData.y = entity.y;
                playerData.specialProgress = entity.specialCOUNTER - 1;
                playerData.ultimateProgress = entity.ultimateProgress - 1;
                playerData.entity = entity;
                lastPlayerData.add(playerData);
            }
        }
    }

    public static void domainState() {
        for(LastPlayerData playerData : lastPlayerData) {
            playerData.entity.x = playerData.x;
            playerData.entity.y = playerData.y;
            playerData.entity.specialCOUNTER = playerData.specialProgress;
            playerData.entity.ultimateProgress = playerData.ultimateProgress;
            playerData.entity.xSpeed = 0;
            playerData.entity.ySpeed = 0;
        }
    }

    public static void endDomain(Player player) {
        if(TileManager.domainExpansion) {
            lastPlayerData.clear();
            TileManager.domainExpansion = false;
        }
    }
}
