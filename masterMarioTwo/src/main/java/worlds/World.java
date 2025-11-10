package worlds;

public class World {
}


/*
import com.eyeoverthink.Handler;
import com.eyeoverthink.entity.EntityManager;
import com.eyeoverthink.entity.creatures.Player;
import com.eyeoverthink.entity.statics.*;
import com.eyeoverthink.items.Item;
import com.eyeoverthink.items.ItemManager;
import com.eyeoverthink.tiles.CementTile;
import com.eyeoverthink.tiles.CrossWalkTile;
import com.eyeoverthink.tiles.SwimmingPoolOne;
import com.eyeoverthink.tiles.Tile;
import com.eyeoverthink.utils.Utils;

import java.awt.*;
// TODO world txt first row our width and height , second row starting x and y, - rest represent the world - and the numbers are

// todo : In Our Tile Class is where we add constants for maps
// the id's for my images -

public class World {

    private Handler handler

            ;
    private int width, height;
    private int spawnX, spawnY;
    private int levelNumber = 0;
    private int[][] tiles;

    // our Item Manager
    private ItemManager itemManager;
    // entities
    private EntityManager entityManager;


    public World(Handler handler, String path){
        this.handler = handler;
        entityManager = new EntityManager(handler, new Player(handler, 100, 100));
        itemManager = new ItemManager(handler);

        // TODO: Test tree, and image input  code - using our entity manager instead of map generation
        /// TODO : using the id's :


        // todo : this is our static area for inventory

        // entityManager.addEntity(new SwimmingPoolOne(handler, 360 ,150));
         entityManager.addEntity(new RedTree(handler, 100 ,300));
        entityManager.addEntity(new RedTree(handler, 337 ,334));
        entityManager.addEntity(new RedTree(handler, 150 ,290));


        entityManager.addEntity(new LittleRedTree(handler, 425 ,425));
        entityManager.addEntity(new LittleRedTree(handler, 123 ,101));
        entityManager.addEntity(new LittleRedTree(handler, 267 ,80));
        entityManager.addEntity(new LittleRedTree(handler, 397 ,240));

        entityManager.addEntity(new RedTree(handler, 455 ,5));
        entityManager.addEntity(new Tree(handler, 5 ,399));
        entityManager.addEntity(new LittleRedTree(handler, 186 ,80));
        entityManager.addEntity(new RedTree(handler, 229 ,401));



        // load world
        loadWorld(path);
        // todo : load player to spawn point -- based on game data - set entities
        entityManager.getPlayer().setX(spawnX);
        entityManager.getPlayer().setY(spawnY);


    }


    // todo : our tick is our DT loop, to interate our program - overloaded function

    public void tick(){
        itemManager.tick();
        entityManager.tick();

    }

// todo : our render method below renders our bricks - and other map data
    public void render(Graphics g) {

        // render bricks
        int xStart = (int) Math.max(0, (handler.getGameCamera().getXOffset() / Tile.TILE_WIDTH));
        int xEnd = (int)Math.min(width, (handler.getGameCamera().getXOffset() + handler.getWidth()) / Tile.TILE_WIDTH + 1);
        int yStart = (int)Math.max(0, (handler.getGameCamera().getYOffset() / Tile.TILE_HEIGHT));
        int yEnd = (int)Math.min(height, (handler.getGameCamera().getYOffset() + handler.getHeight()) / Tile.TILE_HEIGHT + 1);;
        for (int y = yStart; y < yEnd; y++){
            for (int x = xStart; x < xEnd; x++) {
                // TODO: This is our game camera xOffset and yOffset : below we apply camera offset
                getTile(x, y).render(g, (int)(x * Tile.TILE_WIDTH - handler.getGameCamera().getXOffset()),
                        (int)(y * Tile.TILE_HEIGHT - handler.getGameCamera().getYOffset()));
            }
        }
        // todo : our items get rendered here - before the entities
        itemManager.render(g);


        // todo : here we render entities - it is order specific -
        entityManager.render(g);

    }

    public Tile getTile(int x, int y){

        if (x < 0 || y < 0 || x >= width || y >= height){
            // todo : our default tile printed if error loading - grass
            return Tile.cementTile;
        }
        Tile t = Tile.tiles[tiles[x][y]];
        if (t == null) {
            return Tile.cementTile; //TODO return block by default
        }
        return t;
    }


    public Handler getHandler() {
        return handler;
    }

    public void setHandler(Handler handler) {
        this.handler = handler;
    }

    public ItemManager getItemManager() {
        return itemManager;
    }

    public void setItemManager(ItemManager itemManager) {
        this.itemManager = itemManager;
    }

    private void loadWorld(String path) {



        // parse level information String
        String  file = Utils.loadFileAsString(path); // + levelNumber
        String [] tokens = file.split( "\\s+"); // looking for white space
        // parse level information Integers - width height
        width = Utils.parseInt(tokens[0]);
        height = Utils.parseInt(tokens[1]);

        // parse spawn location
        spawnX = Utils.parseInt(tokens[2]);
        spawnY = Utils.parseInt(tokens[3]);

        tiles = new int[width][height];
        for (int y = 0; y < height; y++){
            for (int x = 0; x < width; x++){
                tiles[x][y] = Utils.parseInt(tokens[(x + y * width) + 4]);
            }
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight(){
        return height;
    }


    public EntityManager getEntityManager() {
        return entityManager;
    }

    public void setEntityManager(EntityManager entityManager) {
        this.entityManager = entityManager;
    }


}

 */