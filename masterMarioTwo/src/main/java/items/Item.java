package items;

public class Item {
}


/*
import com.eyeoverthink.Handler;
import com.eyeoverthink.gfx.Assets;

import java.awt.*;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;

// todo : In Our Tile Class is where we add constants for maps


// todo : 04/02/22 - 1:40 pm - Item picked up - inventory

public class Item {
    // todo : Out Handler class constants - In Our Tile Class is where we add constants for maps
    public static Item[] items = new Item[256];
    public static Item wood = new Item(Assets.woodenStick, " Piece of Wood", 0);
    public static Item littleSword = new Item(Assets.smallSword, "Small Sword", 1);
    public static Item woodAx = new Item(Assets.woodenAx, " Wooden Ax", 2);
    public static Item fancyLeatherArmor = new Item(Assets.fancyLeatherArmor, " Fancy Leather Armor", 3);
    public static Item woodShield = new Item(Assets.woodenShield, " Wooden Shield", 4);
    public static Item blackBoots = new Item(Assets.blackBoots, " Black Boots", 5);
    public static Item leatherShirt = new Item(Assets.leatherShirt, " Leather Shirt", 6);
    public static Item leatherArmor = new Item(Assets.leatherArmor, " Leather Armor", 7);
    public static Item fancyArmor = new Item(Assets.fancyArmor, " Fancy Armor", 8);
    public static Item pickAx = new Item(Assets.pickAxe, " Pick Ax", 9);


    // todo : Our Item class constants
    public static final int ITEM_WIDTH = 32, ITEM_HEIGHT = 32;

    protected Handler handler;
    protected BufferedImage texture;
    protected String name;
    protected final int id;
    protected Rectangle bounds;

    protected int x, y, count;
    protected boolean pickedUp = false;

    public Item(BufferedImage texture, String name, int id) {
        this.texture = texture;
        this.name = name;
        this.id = id;
        count = 1;
        bounds = new Rectangle(x, y, ITEM_WIDTH, ITEM_HEIGHT);

        items[id] = this;
    }

    public boolean isPickedUp() {
        return pickedUp;
    }

    public void tick(){
        if (handler.getWorld().getEntityManager().getPlayer().getCollisionBounds(0f, 0f).intersects(bounds)) {
           pickedUp = true;
           handler.getWorld().getEntityManager().getPlayer().getInventory().addItem(this);
        }
    }

    public void render(Graphics g) {
        if (handler == null)
            return;
        // todo : here we overload our render class - to avoid other functions needing to send extra variables
        render(g,  (int)(x - handler.getGameCamera().getXOffset()),(int) (y - handler.getGameCamera().getYOffset()));
    }

    public void render(Graphics g, int x, int y) {

        g.drawImage(texture, x, y, ITEM_WIDTH, ITEM_HEIGHT, null);
    }

    public BufferedImage getTexture() {
        return texture;
    }

    public void setTexture(BufferedImage texture) {
        this.texture = texture;
    }

    public Item createNew(int x , int y) {
        Item i = new Item(texture, name, id);
        i.setPosition(x, y);
        return i;
    }

// todo : to debug
    public Item createNew(int count) {
        Item i = new Item(texture, name, id);
        i.setPickedUp(true);
        i.setCount(count);
        return i;
    }

    public void setPosition(int x, int y){
        this.x = x;
        this.y = y;
        bounds.x= x;
        bounds.y = y;
    }


    public void setPickedUp(boolean pickedUp) {
        this.pickedUp = pickedUp;
    }

    // todo : getters and setters
    public Handler getHandler() {
        return handler;
    }

    public void setHandler(Handler handler) {
        this.handler = handler;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}

 */