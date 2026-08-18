package Avatar;

import Avatar.Characters.*;
import Avatar.Characters.Calculus;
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
        addCharacter("Duck", 0, 0, 24, 12);
        addCharacter("Rice", 12, 0, 24, 12);
        addCharacter("Zombie", 12, 0, 24, 12);
        addCharacter("Guy", 0, 0, 24, 12);
        addCharacter("Jaydown", 0, 100, 500, 250);
        addCharacter("Math", 0, 0, 24, 12);
        addCharacter("Lee", 32, 0, 64, 48);
    }

    public static Avatar getCharacter(String Character, GamePanel gp) {
        return switch (Character) {
            case "Duck" -> new Duck(gp);
            case "Rice" -> new Rice(gp);
            case "Zombie" -> new Zombie(gp);
            case "Guy" -> new Guy(gp);
            case "Jaydown" -> new Jaydown(gp);
            case "Math" -> new Calculus(gp);
            case "Lee" -> new Lee(gp);
            default -> null;
        };
    }

    public static BufferedImage[] getPlayerImages(String character){
        characterImages[0] = getImage("player/" + character + "/character_images/" + character + "_RightWalk1");
        characterImages[1] = getImage("player/" + character + "/character_images/" + character + "_RightWalk2");
        characterImages[2] = getImage("player/" + character + "/character_images/" + character + "_RightWalk3");
        characterImages[3] = getImage("player/" + character + "/character_images/" + character + "_RightWalk4");
        characterImages[4] = getImage("player/" + character + "/character_images/" + character + "_LeftWalk1");
        characterImages[5] = getImage("player/" + character + "/character_images/" + character + "_LeftWalk2");
        characterImages[6] = getImage("player/" + character + "/character_images/" + character + "_LeftWalk3");
        characterImages[7] = getImage("player/" + character + "/character_images/" + character + "_LeftWalk4");
        characterImages[8] = getImage("player/" + character + "/character_images/" + character + "_RightJump");
        characterImages[9] = getImage("player/" + character + "/character_images/" + character + "_LeftJump");
        characterImages[10] = getImage("player/" + character + "/character_images/" + character + "_RightDown");
        characterImages[11] = getImage("player/" + character + "/character_images/" + character + "_LeftDown");
        return characterImages;
    }

    public static void addCharacter(String name, int x, int y, int width, int height) {
        Avatar character = new Avatar();
        character.name = name;
        character.characterImages = getPlayerImages(name);
        character.characterSelection = character.characterImages[0].getSubimage(x, y, width, height);
        characters.add(character);
    }

    public static BufferedImage getImage(String filePath) {
        try {image = ImageIO.read((CharacterManager.class.getClassLoader().getResourceAsStream( filePath + ".png")));}
        catch (Exception e) {
            try {image = ImageIO.read(Objects.requireNonNull(CharacterManager.class.getClassLoader().getResourceAsStream("menu/error/Missing_Tile.png"))); System.out.println("Error: " + filePath + " not found");} catch (
                    IOException ex) {throw new RuntimeException(ex);}}
        return image;
    }
}