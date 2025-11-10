package gfx;

public class GameCamera {
}


/*

import com.eyeoverthink.Handler;
import com.eyeoverthink.entity.Entity;
import com.eyeoverthink.tiles.Tile;

public class GameCamera {


    private float XOffset, YOffset;
    private Handler handler;

    public GameCamera(Handler handler, float XOffset, float YOffset){
        this.handler = handler;
        this.XOffset = XOffset;
        this.YOffset = YOffset;
    }

    public void checkBlankSpace(){
        if (XOffset < 0){
            XOffset = 0;
        } else if (XOffset > handler.getWorld().getWidth() * Tile.TILE_WIDTH - handler.getWidth()){
            XOffset = handler.getWorld().getWidth() * Tile.TILE_WIDTH - handler.getWidth();

        }
        if (YOffset < 0) {
            YOffset = 0;
        } else if (YOffset > handler.getWorld().getHeight() * Tile.TILE_HEIGHT - handler.getHeight()){
            YOffset = handler.getWorld().getHeight() * Tile.TILE_HEIGHT - handler.getHeight();

        }
    }

    public void centerOnEntity(Entity e){
        XOffset = e.getX() - handler.getWidth() / 2 + e.getWidth() / 2;
        YOffset = e.getY() - handler.getHeight() / 2+ e.getHeight() / 2;
        checkBlankSpace();
    }

    public void move(float xAmount, float yAmount){
        XOffset += xAmount;
        YOffset += yAmount;
        checkBlankSpace();
    }

    public float getXOffset() {
        return XOffset;
    }



    public float getYOffset() {
        return YOffset;
    }

    public void setXOffset(float XOffset) {
        this.XOffset = XOffset;
        //checkBlankSpace();
    }

    public void setYOffset(float YOffset) {
        this.YOffset = YOffset;
        //checkBlankSpace();
    }
}

 */