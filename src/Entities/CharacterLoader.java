package Entities;

import Constants.CharacterAttributes;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class CharacterLoader {
    static BufferedImage[] characterImages = new BufferedImage[12];
    static BufferedImage image;

    static Character Duck = new Character();
    static Character Rice = new Character();
    static Character Zombie = new Character();
    static Character Guy = new Character();
    static Character Math = new Character();

    public static void init() {
        Duck.characterImages = getPlayerImages("Duck");
        Duck.inertia = CharacterAttributes.duckInertia;
        Duck.xSpeed = CharacterAttributes.duckSpeed;
        Duck.maxHealth = CharacterAttributes.duckHealth;
        Duck.ultimateDELAY = CharacterAttributes.duckUltimateDelay;
        Duck.basicCOOLDOWN = CharacterAttributes.duckBasicCooldown;
        Duck.specialCOOLDOWN = CharacterAttributes.duckSpecialCOOLDOWN;

        Rice.characterImages = getPlayerImages("Rice");
        Rice.inertia = CharacterAttributes.riceInertia;
        Rice.xSpeed = CharacterAttributes.riceSpeed;
        Rice.maxHealth = CharacterAttributes.riceHealth;
        Rice.ultimateDELAY = CharacterAttributes.riceUltimateDelay;
        Rice.basicCOOLDOWN = CharacterAttributes.riceBasicCooldown;
        Rice.specialCOOLDOWN = CharacterAttributes.riceSpecialCOOLDOWN;

        Zombie.characterImages = getPlayerImages("Zombie");
        Zombie.inertia = CharacterAttributes.zombieInertia;
        Zombie.xSpeed = CharacterAttributes.zombieSpeed;
        Zombie.maxHealth = CharacterAttributes.zombieHealth;
        Zombie.ultimateDELAY = CharacterAttributes.zombieUltimateDelay;
        Zombie.basicCOOLDOWN = CharacterAttributes.zombieBasicCooldown;
        Zombie.specialCOOLDOWN = CharacterAttributes.zombieSpecialCOOLDOWN;

        Guy.characterImages = getPlayerImages("Guy");
        Guy.inertia = CharacterAttributes.guyInertia;
        Guy.xSpeed = CharacterAttributes.guySpeed;
        Guy.maxHealth = CharacterAttributes.guyHealth;
        Guy.ultimateDELAY = CharacterAttributes.guyUltimateDelay;
        Guy.basicCOOLDOWN = CharacterAttributes.guyBasicCooldown;
        Guy.specialCOOLDOWN = CharacterAttributes.guySpecialCOOLDOWN;

        Math.characterImages = getPlayerImages("Math");
        Math.inertia = CharacterAttributes.mathInertia;
        Math.xSpeed = CharacterAttributes.mathSpeed;
        Math.maxHealth = CharacterAttributes.mathHealth;
        Math.ultimateDELAY = CharacterAttributes.mathUltimateDelay;
        Math.basicCOOLDOWN = CharacterAttributes.mathBasicCooldown;
        Math.specialCOOLDOWN = CharacterAttributes.mathSpecialCOOLDOWN;
    }

    public static Character getCharacter(String Character) {
        Character character = new Character();
        switch(Character) {
            case "Duck":
                character = Duck;
                break;
            case "Rice":
                character = Rice;
                break;
            case "Zombie":
                character = Zombie;
                break;
            case "Guy":
                character = Guy;
                break;
            case "Math":
                character = Math;
                break;
        }
        return character;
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