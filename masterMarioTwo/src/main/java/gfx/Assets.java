package gfx;

public class Assets {
}


/*
package com.eyeoverthink.gfx;

import java.awt.*;
import java.awt.image.BufferedImage;

// todo : In Our Tile Class is where we add constants for maps

public class Assets {

    // Todo This is the class that creates our spritesheets , animations, items and charecters - create a Tile and a State
    // Todo : when adding objects - make sure to create a tile - game state - and add an ID to the image
    // TODO : for map generation - Our Creature and Entity Class must be observed

    public static BufferedImage[] player_down;
    public static BufferedImage[] player_up;
    public static BufferedImage[] player_left;
    public static BufferedImage[] player_right;
    public static BufferedImage[] player_still;
    public static BufferedImage[] new_sprite;

    public static BufferedImage[] btn_start;

    // font area

    public static Font font_28, font_40, font_14;

    private static final int width = 16, height = 16, menuBlockWidth = 600, menuBlockHeight = 336, yStart = 75, nextSection = menuBlockHeight + yStart ;
    private static final int alexKidWidth = 16;
    private static final int alexKidHeight = 26;
    private static final int alexKidStartingPosition = 17;
    private static final int oneRow = 17;
    private static final int twoRows = 34;
    private static final int threeRows = 41;
    private static final int fourRows = 58;
    private static final int fiveRows  = 76;
    private static final int sixRows = 93;
    private static final int sevenRows = 110;
    private static final int eightRows = 127;
    public static final int nineRows = 144;
    private static final int  first = 0, second = 16, third = 32, fourth = 48, fifth = 64, sixth = 80, seventh = 96;

    public static BufferedImage brick,centerGrass2, leftGrassCorner, grassBorderTop, rightGrassCorner,
            bottomLeftGrassCorner, centerLeftGrass, bottomRightGrassCorner , grassBorderBottom
            ,myMario,swimmingPoolOne, grassSquareOne ,cementSquareOne, cementTile,brownCementSquareOne ,
            texturedBrick, questionBlock, grass, bush, stone, person, enemy, personStep, bigTreeFull,
            redTreeFull, littleRedTree, woodenStick, smallSword, woodenAx, woodenShield, fancyLeatherArmor,
            pickAxe, cement, crossWalkLeftToRight, crossBow, bigSword, blackBoots, chainMail,
            leatherArmor, leatherShirt, fancyArmor, theInventoryScreen, mySecondInventoryScreen,
            inventoryScreenCrop,myNewInventoryScreenCrop, menuWindow, theMenuWindow;


public Assets() {


}

    public static void init(){

    // Font : emmett - size 28

    font_28 = FontLoader.loadFont("res/fonts/slkscr.ttf", 28);
    font_14 = FontLoader.loadFont("res/fonts/slkscr.ttf", 14);
    font_40 = FontLoader.loadFont("res/fonts/slkscr.ttf", 40);

    /*
    TODO this is the are that created our spritesheets and our game items

Spritesheet playButton = new Spritesheet(ImageLoader.loadImage("/StandardButtons/PlayButton.png"));
    Spritesheet playButtonPressed = new Spritesheet(ImageLoader.loadImage("/StandardButtons/PlayButtonPressed.png"));
    Spritesheet itemSheet = new Spritesheet(ImageLoader.loadImage("/res/textures/items.png"));
    Spritesheet tileSheet = new Spritesheet(ImageLoader.loadImage("/textures/tilemap_packed.png"));
    Spritesheet decorationSheet = new Spritesheet(ImageLoader.loadImage("/res/textures/spritesheets/decorationsAndBlocks.png"));
    Spritesheet spriteMarioSheet = new Spritesheet(ImageLoader.loadImage("/res/textures/spritesheet.png"));
    Spritesheet sheet = new Spritesheet(ImageLoader.loadImage("/res/textures/alekKidOnBike.png"));
    Spritesheet icons = new Spritesheet(ImageLoader.loadImage("/res/textures/spritesheets/icons.png"));
    // Spritesheet menuWindow = new Spritesheet(ImageLoader.loadImage("/textures/inventoryScreen.png"));
    Spritesheet inventorySheet = new Spritesheet(ImageLoader.loadImage("/ItemsAndEffects/items1.png"));
    Spritesheet myInventoryScreen = new Spritesheet(ImageLoader.loadImage("/ItemsAndEffects/Gui-Set.png"));

    Spritesheet myNewInventoryScreen = new Spritesheet(ImageLoader.loadImage("/ItemsAndEffects/Gui-Set.png"));
        theInventoryScreen = myNewInventoryScreen.crop(0, 0, 64, 64);


                mySecondInventoryScreen = myInventoryScreen.crop(0, 75, 600, 336);
                // myNewInventoryScreenCrop = myNewInventoryScreen.crop(0, 0, 192, 192);
                // myWindowCrop = myWindowOne.crop(0, 0, 192, 192);
                //theMenuWindow = menuWindow.crop(0, 0, 64, 64);


// TODO : start button

                btn_start = new BufferedImage[2];

                btn_start[0] = playButton.crop(0, 0, 192, 128);
                btn_start[1] = playButtonPressed.crop(0, 0, 192, 128);

// TODO : our player animations

                player_still = new BufferedImage[3];
                player_still[0] =  tileSheet.crop(second * 24, second * 9, width, height);
                player_still[1] =  tileSheet.crop(second * 24, second * 9, width, height);
                player_still[2] =  tileSheet.crop(second * 24, second * 9, width, height);



                player_up = new BufferedImage[3];
                player_up[0] =  tileSheet.crop(second * 25, second * 9, width, height);
                player_up[1] =  tileSheet.crop(second * 25, second * 10, width, height);
                player_up[2] =  tileSheet.crop(second * 25, second * 11, width, height);

                player_right = new BufferedImage[3];
                player_right[0] =  tileSheet.crop(second * 26, second * 9, width, height);
                player_right[1] =  tileSheet.crop(second * 26, second * 10, width, height);
                player_right[2] =  tileSheet.crop(second * 26, second * 11, width, height);

                player_down = new BufferedImage[3];
                player_down[0] =  tileSheet.crop(second * 24, second * 9, width, height);
                player_down[1] =  tileSheet.crop(second * 24, second * 10, width, height);
                player_down[2] =  tileSheet.crop(second * 24, second * 11, width, height);

                player_left = new BufferedImage[3];
                player_left[0] =  tileSheet.crop(second * 23, second * 9, width, height);
                player_left[1] =  tileSheet.crop(second * 23, second * 10, width, height);
                player_left[2] =  tileSheet.crop(second * 23, second * 11, width, height);



                // TODO : update game images to reflect the timesheet - and remove mario test items

                texturedBrick = itemSheet.crop(sixth, first, 16, 16);
                brick = itemSheet.crop(fifth, first, width, height);
                questionBlock = itemSheet.crop(first, first, width, height);
                // grass = decorationSheet.crop(fourth, sixth, width, height);
                grass = tileSheet.crop(second, second, width, height);
                cement = tileSheet.crop(second * 9, second * 16, width, height);
                crossWalkLeftToRight = tileSheet.crop(second * 10, first , width * 2, height * 2);
                // TODO update tiles and names

                centerGrass2 = tileSheet.crop(second, second, width, height);
                leftGrassCorner = tileSheet.crop(first, first, width, height);
                grassBorderTop = tileSheet.crop(second, first, width, height);
                rightGrassCorner = tileSheet.crop(third, first, width, height);
                bottomLeftGrassCorner = tileSheet.crop(first, third, width, height);
                centerLeftGrass = tileSheet.crop(second, first, width, height);
                bottomRightGrassCorner = tileSheet.crop(third, third, width, height);
                grassBorderBottom = tileSheet.crop(third, second, width, height);
                // bush = decorationSheet.crop(seventh, sixth, width, height);
                bush = tileSheet.crop(second * 22, sixth * 2, width, height);

                // TODO : update these images


                stone = tileSheet.crop(second, first, width, height);
                personStep = sheet.crop(alexKidStartingPosition + alexKidStartingPosition, first, alexKidWidth, alexKidHeight);
                person = sheet.crop(alexKidStartingPosition, first, alexKidWidth, alexKidHeight);
                enemy = sheet.crop(third, second, width, height);
                myMario = icons.crop(0, 0, 32, 32);

                // TODO images with collision detection

                // TODO : Replicate the structure below for streets and buildings



                bigTreeFull = tileSheet.crop(second * 16, second * 8, width, height * 2);

                redTreeFull =  tileSheet.crop(second * 16, second * 11, width, height * 2);

                littleRedTree =  tileSheet.crop(second * 17, second * 11, width, height * 2);

                // TODO : these images are 3 by 3 blocks of images - the bounds need to be updated to allow
                // TODO : for the player to walk up staire and on top of the images


                cementSquareOne = tileSheet.crop(second * 11, first , width * 2, height * 2);
                grassSquareOne = tileSheet.crop(first, first , width * 2, height * 2);
                cementTile = tileSheet.crop(fourth, second * 16 , width, height);

                brownCementSquareOne = tileSheet.crop(second * 11, fourth , width * 2, height * 2);

                swimmingPoolOne = tileSheet.crop(second * 11, seventh , width * 2, height * 2);

                // todo : items

                woodenStick = inventorySheet.crop(second * 10, second * 3 , 32, 32);

                // todo : this positioning works by skippin 2 rows
                smallSword = inventorySheet.crop(second * 16, first , 32, 32);
                woodenAx = inventorySheet.crop(third, first , 32, 32);
                woodenShield = inventorySheet.crop(fifth, first , 32, 32);
                pickAxe = inventorySheet.crop(seventh, first , 32, 32);
                fancyLeatherArmor = inventorySheet.crop(fifth, first , 32, 32);

                crossBow = inventorySheet.crop(seventh, first , 32, 32);
                bigSword = inventorySheet.crop(second * 10, first , 32, 32);
                blackBoots = inventorySheet.crop(second * 15, first , width, height);
                chainMail = inventorySheet.crop(seventh, second , width, height);
                leatherArmor = inventorySheet.crop(seventh, third , width, height);
                leatherShirt = inventorySheet.crop(sixth, first , width, height);
                fancyArmor = inventorySheet.crop(seventh, fourth , width * 2, height);




                }


                }


 */