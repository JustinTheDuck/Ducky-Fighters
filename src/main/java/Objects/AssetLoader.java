package Objects;

import Objects.Projectiles.*;

import java.awt.image.BufferedImage;

import static Avatar.CharacterManager.getImage;

public class AssetLoader {
    public static void loadFireballImages() {
        Fireball.left_1 = getImage("projectiles/fireball/Fireball_Left1");
        Fireball.left_2 = getImage("projectiles/fireball/Fireball_Left2");
        Fireball.left_3 = getImage("projectiles/fireball/Fireball_Left3");
        Fireball.left_4 = getImage("projectiles/fireball/Fireball_Left4");
        Fireball.right_1 = getImage("projectiles/fireball/Fireball_Right1");
        Fireball.right_2 = getImage("projectiles/fireball/Fireball_Right2");
        Fireball.right_3 = getImage("projectiles/fireball/Fireball_Right3");
        Fireball.right_4 = getImage("projectiles/fireball/Fireball_Right4");
    }
    public static void loadFartImages() {
        Fart.image = getImage("projectiles/fart/Fart");
    }
    public static void loadMeatballImage() {
        Meatball.ball_1 = getImage("projectiles/meatball/Meatball_1");
        Meatball.ball_2 = getImage("projectiles/meatball/Meatball_2");
        Meatball.ball_3 = getImage("projectiles/meatball/Meatball_3");
        Meatball.ball_4 = getImage("projectiles/meatball/Meatball_4");
    }
    public static void loadRiceBagImages() {
        RiceBag.bag_1 =  getImage("projectiles/rice_bag/RiceBag_1");
        RiceBag.bag_2 =  getImage("projectiles/rice_bag/RiceBag_2");
        RiceBag.bag_3 =  getImage("projectiles/rice_bag/RiceBag_3");
        RiceBag.bag_4 =  getImage("projectiles/rice_bag/RiceBag_4");
        RiceBag.bag_5 =  getImage("projectiles/rice_bag/RiceBag_5");
        RiceBag.bag_6 =  getImage("projectiles/rice_bag/RiceBag_6");
        RiceBag.bag_7 =  getImage("projectiles/rice_bag/RiceBag_7");
        RiceBag.bag_8 =  getImage("projectiles/rice_bag/RiceBag_8");
    }
    public static void loadSeriesBlasterImages() {
        SeriesBlaster.left_1 = getImage("projectiles/series_blaster/BlasterLeft_1");
        SeriesBlaster.left_2 = getImage("projectiles/series_blaster/BlasterLeft_2");
        SeriesBlaster.left_3 = getImage("projectiles/series_blaster/BlasterLeft_3");
        SeriesBlaster.left_4 = getImage("projectiles/series_blaster/BlasterLeft_4");
        SeriesBlaster.left_5 = getImage("projectiles/series_blaster/BlasterLeft_5");
        SeriesBlaster.right_1 = getImage("projectiles/series_blaster/BlasterRight_1");
        SeriesBlaster.right_2 = getImage("projectiles/series_blaster/BlasterRight_2");
        SeriesBlaster.right_3 = getImage("projectiles/series_blaster/BlasterRight_3");
        SeriesBlaster.right_4 = getImage("projectiles/series_blaster/BlasterRight_4");
        SeriesBlaster.right_5 = getImage("projectiles/series_blaster/BlasterRight_5");
        SeriesBlaster.beamLeft = getImage("projectiles/series_blaster/Beam_Left");
        SeriesBlaster.beamRight = getImage("projectiles/series_blaster/Beam_Right");
    }
    public static void loadSlashImages() {
        Slash.right_1 = getImage("projectiles/slash/Slash_Right1");
        Slash.right_2 = getImage("projectiles/slash/Slash_Right2");
        Slash.right_3 = getImage("projectiles/slash/Slash_Right3");
        Slash.right_4 = getImage("projectiles/slash/Slash_Right4");
        Slash.left_1 = getImage("projectiles/slash/Slash_Left1");
        Slash.left_2 = getImage("projectiles/slash/Slash_Left2");
        Slash.left_3 = getImage("projectiles/slash/Slash_Left3");
        Slash.left_4 = getImage("projectiles/slash/Slash_Left4");
    }
    public static void loadSpikeImages() {
        Spike.image = getImage("projectiles/spike/Meth");
    }
    public static void loadYummyImages() {
        Yummy.food_1 = getImage("projectiles/yummy/food_1");
        Yummy.food_2 = getImage("projectiles/yummy/food_2");
        Yummy.food_3 = getImage("projectiles/yummy/food_3");
        Yummy.food_4 = getImage("projectiles/yummy/food_4");
    }
    public static void loadHongaTongaImages() {
        HongaTonga.volcano_1 = getImage("projectiles/honga_tonga/Volcano_1");
        HongaTonga.volcano_2 = getImage("projectiles/honga_tonga/Volcano_2");
        HongaTonga.volcano_3 = getImage("projectiles/honga_tonga/Volcano_3");
    }
    public static void loadWorldClockImages() {
        BufferedImage fullImage = getImage("projectiles/world_clock/world_clock");
        for(int i = 0; i < WorldClock.images.length; i++) {
            WorldClock.images[i] = fullImage.getSubimage(64 * i, 0, 64, 64);
        }
    }
}
