package Tile.Domains;

import Avatar.Data.LastPlayerData;

import static Tile.Domains.DomainExpansion.lastPlayerData;

public class CalculusDomain {
    public static void suspend() {
        for(LastPlayerData playerData : lastPlayerData) {
            playerData.entity.x = playerData.x;
            playerData.entity.y = playerData.y;
            playerData.entity.xSpeed = 0;
            playerData.entity.ySpeed = 0;
        }
    }
}
