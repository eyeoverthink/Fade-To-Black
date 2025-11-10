package entity.creatures;

public class Creature {
}


/*

import com.eyeoverthink.Game;
import com.eyeoverthink.Handler;
import com.eyeoverthink.entity.Entity;
import com.eyeoverthink.tiles.Tile;

import java.awt.*;

public class Creature extends Entity {


    protected float speed;
    protected float xMove, yMove;




    public static final int DEFAULT_HEALTH = 10;
    public static final float DEFAULT_SPEED = 3.0f;
    public static final int DEFAULT_CREATURE_WIDTH = 64, // or 18 by 24 or 64 by 64
            DEFAULT_CREATURE_HEIGHT = 64;


    public Creature(Handler handler, float x, float y, int width, int height) {
        super(handler,x, y, width, height);
        speed = DEFAULT_SPEED;
        xMove = 0;
        yMove = 0;
    }

    @Override
    public void die() {

    }

    public void move(){
        // check for collisions ahead of where we go left and right
        if (!checkEntityCollisions(xMove, 0f))
            moveX();
        // check for collisions ahead of where we go up and down

        if (!checkEntityCollisions(0f, yMove))
            moveY();


    }

    public void moveX(){  // bound box move right
        if (xMove > 0) {
            int tx = (int)(x + xMove + bounds.x + bounds.width) / Tile.TILE_HEIGHT;
            if (!collisionWidthTile(tx, (int) (y + bounds.y) / Tile.TILE_HEIGHT) && !collisionWidthTile(tx,
                    (int) (y + bounds.y + bounds.height) / Tile.TILE_HEIGHT)){
                x += xMove;
            }else {
                x = tx * Tile.TILE_WIDTH - bounds.x - bounds.width - 1;
            }

        }else if(xMove < 0){ // bound box move left
            int tx = (int)(x + xMove + bounds.x) / Tile.TILE_WIDTH;
            if (!collisionWidthTile(tx, (int) (y + bounds.y) / Tile.TILE_HEIGHT) && !collisionWidthTile(tx,
                    (int) (y + bounds.y + bounds.height) / Tile.TILE_HEIGHT)){
                x += xMove;
            }else {
                x = tx * Tile.TILE_WIDTH + Tile.TILE_WIDTH - bounds.x;
            }


        }

    }

    public void moveY(){ // bound box detect up
        if (yMove < 0 ) {
            int ty = (int )(y + yMove + bounds.y) / Tile.TILE_HEIGHT;
            if (!collisionWidthTile((int) (x + bounds.x) / Tile.TILE_WIDTH, ty) &&
                    !collisionWidthTile((int) (x + bounds.x + bounds.width) / Tile.TILE_WIDTH, ty)) {
                y += yMove;
            }else {
                y = ty * Tile.TILE_HEIGHT + Tile.TILE_HEIGHT - bounds.y;
            }
        }else if (yMove > 0) { // bound box detect down
            int ty = (int )(y + yMove + bounds.y  + bounds.height ) / Tile.TILE_HEIGHT;
            if (!collisionWidthTile((int) (x + bounds.x) / Tile.TILE_WIDTH, ty) &&
                    !collisionWidthTile((int) (x + bounds.x + bounds.width) / Tile.TILE_WIDTH, ty)) {
                y += yMove;
            }else {
            y = ty * Tile.TILE_HEIGHT - bounds.y - bounds.height - 1;
        }


            }
        }



    protected boolean collisionWidthTile(int x, int y){
        return handler.getWorld().getTile(x, y).isSolid();
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public float getSpeed() {
        return speed;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }


    public float getxMove() {
        return xMove;
    }

    public void setxMove(float xMove) {
        this.xMove = xMove;
    }

    public float getyMove() {
        return yMove;
    }

    public void setyMove(float yMove) {
        this.yMove = yMove;
    }

    @Override
    public void tick() {

    }

    @Override
    public void render(Graphics g) {

    }
}

 */