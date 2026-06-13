package Avatar;

import Avatar.Math.Math;
import Constants.CharacterAttributes;
import Main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

public class CharacterManager {
    public static ArrayList<Avatar> characters = new ArrayList<>();
    static BufferedImage[] characterImages = new BufferedImage[12];
    static BufferedImage image;

    public static void init() {
        addCharacter("Duck", CharacterAttributes.duckInertia, CharacterAttributes.duckSpeed, CharacterAttributes.duckHealth, CharacterAttributes.duckUltimateDelay, CharacterAttributes.duckBasicCooldown, CharacterAttributes.duckSpecialCOOLDOWN, 0, 0, 24, 12);
        addCharacter("Rice", CharacterAttributes.riceInertia, CharacterAttributes.riceSpeed, CharacterAttributes.riceHealth, CharacterAttributes.riceUltimateDelay, CharacterAttributes.riceBasicCooldown, CharacterAttributes.riceSpecialCOOLDOWN, 12, 0, 24, 12);
        addCharacter("Zombie", CharacterAttributes.zombieInertia, CharacterAttributes.zombieSpeed, CharacterAttributes.zombieHealth, CharacterAttributes.zombieUltimateDelay, CharacterAttributes.zombieBasicCooldown, CharacterAttributes.zombieSpecialCOOLDOWN, 12, 0, 24, 12);
        addCharacter("Guy", CharacterAttributes.guyInertia, CharacterAttributes.guySpeed, CharacterAttributes.guyHealth, CharacterAttributes.guyUltimateDelay, CharacterAttributes.guyBasicCooldown, CharacterAttributes.guySpecialCOOLDOWN, 0, 0, 24, 12);
        addCharacter("Jaydown", CharacterAttributes.jaydownInertia, CharacterAttributes.jaydownSpeed, CharacterAttributes.jaydownHeath, CharacterAttributes.jaydownUltimateDelay, CharacterAttributes.jaydownBasicCooldown, CharacterAttributes.jaydownSpecialCooldown, 0, 100, 500, 250);
        addCharacter("Math", CharacterAttributes.mathInertia, CharacterAttributes.mathSpeed, CharacterAttributes.mathHealth, CharacterAttributes.mathUltimateDelay, CharacterAttributes.mathBasicCooldown, CharacterAttributes.mathSpecialCOOLDOWN, 0, 0, 24, 12);
    }

    public static Avatar getCharacter(String Character, GamePanel gp) {
        Avatar avatar = null;
        if (Character.equals("Duck")) {avatar = new Duck(gp);}
        else if (Character.equals("Rice")) {avatar = new Rice(gp);}
        else if (Character.equals("Zombie")) {avatar = new Zombie(gp);}
        else if (Character.equals("Guy")) {avatar = new Guy(gp);}
        else if (Character.equals("Jaydown")) {avatar = new Jaydown(gp);}
        else if (Character.equals("Math")) {avatar = new Math(gp);}
        return avatar;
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

    public static void addCharacter(String name, int inertia, int xSpeed, int maxHealth, int ultimateDelay, int basicCooldown, int specialCooldown, int x, int y, int width, int height) {
        Avatar character = new Avatar();
        character.name = name;
        character.characterImages = getPlayerImages(name);
        character.inertia = inertia;
        character.xSpeed = xSpeed;
        character.maxHealth = maxHealth;
        character.ultimateDELAY = ultimateDelay;
        character.basicCOOLDOWN = basicCooldown;
        character.specialCOOLDOWN = specialCooldown;
        character.characterSelection = character.characterImages[0].getSubimage(x, y, width, height);
        characters.add(character);
    }

    public static BufferedImage getImage(String filePath) {
        try {image = ImageIO.read((CharacterManager.class.getClassLoader().getResourceAsStream("player/" + filePath + ".png")));}
        catch (Exception e) {
            try {image = ImageIO.read(Objects.requireNonNull(CharacterManager.class.getClassLoader().getResourceAsStream("menu/error/Missing_Tile.png"))); System.out.println("Error: " + filePath + " not found");} catch (
                    IOException ex) {throw new RuntimeException(ex);}}
        return image;
    }
}