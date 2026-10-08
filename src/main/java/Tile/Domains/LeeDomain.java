package Tile.Domains;

import Avatar.Data.LastPlayerData;
import Constants.CharacterAttributes;

import java.util.Random;

import static Tile.Domains.DomainExpansion.lastPlayerData;

public class LeeDomain {
    static final int minSpeed = 1;
    static final int maxSpeed = 30;
    static final double minAcceleration = 0.1;
    static final double maxAcceleration = 0.7;

    public static void randomPhysics() {
        for(LastPlayerData playerData : lastPlayerData) {
            Random rand = new Random();
            playerData.entity.maxSpeed = rand.nextInt(minSpeed, maxSpeed);
            playerData.entity.baseAcceleration = rand.nextDouble(minAcceleration, maxAcceleration);
            playerData.entity.jumpSpeed = rand.nextInt(minSpeed, maxSpeed);
            playerData.entity.gravity = rand.nextDouble(minAcceleration, maxAcceleration);
        }
    }

    public static void resetPhysics() {
        for(LastPlayerData playerData : lastPlayerData) {
            if(playerData.entity.avatar != null) {
                playerData.entity.maxSpeed = playerData.entity.avatar.maxSpeed;
                playerData.entity.baseAcceleration = CharacterAttributes.baseAcceleration;
                playerData.entity.jumpSpeed = CharacterAttributes.jumpSpeed;
                playerData.entity.gravity = CharacterAttributes.gravity;
            }
        }
    }
}
