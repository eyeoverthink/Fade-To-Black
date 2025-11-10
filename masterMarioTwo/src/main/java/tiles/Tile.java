package tiles;

public class Tile {
}


/*

import com.eyeoverthink.entity.statics.CementSquareOne;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Tile {


    // TODO : This is where we map out game image ID's to images - we use static tile constants GAMEMAP

    public static Tile[] tiles = new Tile[256];

    //
    public static Tile grassTile = new GrassTile(5); // was 0
    public static Tile cementTile = new CementTile(0); // was 5
    public static Tile crossWalkLeftRight = new CrossWalkTile(6); // was 6
    public static Tile bushTile = new BushesTile(1);
    public static Tile brickTile = new BrickTile(2); // was 2
    public static Tile questionBlockTile = new QuestionBlockTile(3);
    public static Tile blockTile = new BlockTile(4);

    public static final int TILE_WIDTH = 64, TILE_HEIGHT = 64; // 64 by 64 was huge
    protected BufferedImage texture;
    private final int id;

    public Tile(BufferedImage texture, int id){
        this.texture = texture;
        this.id = id;

        tiles[id] = this;

    }


    public void tick(){

    }



    public void render(Graphics g, int x, int y){
        g.drawImage(texture, x, y, TILE_WIDTH, TILE_HEIGHT, null );
    }



    public boolean isSolid(){
        return false;
    }



    public int getId(){
        return id;
    }
}

 */