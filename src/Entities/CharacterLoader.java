package Entities;

import Constants.CharacterAttributes;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class CharacterLoader {
    //Default values
    static int xSpeed = 10;
    static int maxHealth = 10000;
    static int ultimateDELAY = 50;
    static int basicCOOLDOWN = -1;
    static int inertia = 1;
    static BufferedImage[] characterImages = new BufferedImage[12];
    static BufferedImage image;


    public static int getCharacterSpeed(String Character) {
        switch(Character){
            case "Duck":
                xSpeed = CharacterAttributes.duckSpeed;
                break;
            case"Rice":
                xSpeed = CharacterAttributes.riceSpeed;
                break;
            case "Zombie":
                xSpeed = CharacterAttributes.zombieSpeed;
                break;
            case "Guy":
                xSpeed = CharacterAttributes.guySpeed;
                break;
            case "Math":
                xSpeed = CharacterAttributes.mathSpeed;
                break;
        }
        return xSpeed;
    }

    public static int getBasicCOODOWN(String Character) {
        switch(Character){
            case"Duck", "Zombie","Math":
                basicCOOLDOWN = 60;
                break;
            case"Rice":
                basicCOOLDOWN = -1;
                break;
            case "Guy":
                basicCOOLDOWN = 180;
                break;
        }
        return basicCOOLDOWN;
    }

    public static int getCharacterMaxHealth(String Character) {
        switch(Character){
            case "Duck":
                maxHealth = CharacterAttributes.duckHealth;
                break;
            case "Rice":
                maxHealth = CharacterAttributes.riceHealth;
                break;
            case "Zombie":
                maxHealth = CharacterAttributes.zombieHealth;
                break;
            case "Guy":
                maxHealth = CharacterAttributes.guyHealth;
                break;
            case "Math":
                maxHealth = CharacterAttributes.mathHealth;
                break;
        }
        return maxHealth;
    }

    public static int getCharacterUltimateDelay(String Character) {
        switch(Character){
            case "Duck":
                ultimateDELAY = CharacterAttributes.duckUltimateDelay;
                break;
            case "Rice":
                ultimateDELAY = CharacterAttributes.riceUltimateDelay;
                break;
            case "Zombie":
                ultimateDELAY = CharacterAttributes.zombieUltimateDelay;
                break;
            case "Guy":
                ultimateDELAY = CharacterAttributes.guyUltimateDelay;
                break;
            case "Math":
                ultimateDELAY = CharacterAttributes.mathUltimateDelay;
                break;
        }
        return ultimateDELAY;
    }

    public static int getCharacterInertia(String Character) {
        switch(Character){
            case "Duck":
                inertia = CharacterAttributes.duckInertia;
                break;
            case "Rice":
                inertia = CharacterAttributes.riceInertia;
                break;
            case "Zombie":
                inertia = CharacterAttributes.zombieInertia;
                break;
            case "Guy":
                inertia = CharacterAttributes.guyInertia;
                break;
            case "Jaydown":
                inertia = 10;
                break;
            case "Math":
                inertia = CharacterAttributes.mathInertia;
                break;
        }
        return inertia;
    }


    public static BufferedImage[] getPlayerImages(String character){
        characterImages[0] = getImage(character + "/character_images/" + character + "_RightWalk1");
        characterImages[1] = getImage(character + "/character_images/" + character + "_RightWalk2");
        characterImages[2] = getImage(character + "/character_images/" + character + "_RightWalk3");
        characterImages[3] = getImage(character + "/character_images/" + character + "_RightWalk4");
        characterImages[4] = getImage(character + "/character_images/" + character + "_LeftWalk1");
        characterImages[5] = getImage(character + "/character_images/" + character + "_LeftWalk2");
        characterImages[6] = getImage(character + "/character_images/" + character + "_LeftWalk3");
        characterImages[7] = getImage(character + "/character_images/" + character + "_LeftWalk4");
        characterImages[8] = getImage(character + "/character_images/" + character + "_RightJump");
        characterImages[9] = getImage(character + "/character_images/" + character + "_LeftJump");
        characterImages[10] = getImage(character + "/character_images/" + character + "_RightDown");
        characterImages[11] = getImage(character + "/character_images/" + character + "_LeftDown");
        return characterImages;
    }

    public static BufferedImage getImage(String filePath) {
        try {image = ImageIO.read((CharacterLoader.class.getClassLoader().getResourceAsStream("player/" + filePath + ".png")));}
        catch (Exception e) {
            try {image = ImageIO.read(Objects.requireNonNull(CharacterLoader.class.getClassLoader().getResourceAsStream("menu/error/Missing_Tile.png"))); System.out.println("Error: " + filePath + " not found");} catch (
                    IOException ex) {throw new RuntimeException(ex);}}
        return image;
    }
}