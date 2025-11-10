package inventory;

public class Inventory {
}


/*
import com.eyeoverthink.Handler;
import com.eyeoverthink.gfx.Assets;
import com.eyeoverthink.gfx.Text;
import com.eyeoverthink.items.Item;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

import static com.eyeoverthink.gfx.Assets.font_14;
import static com.eyeoverthink.gfx.Assets.font_28;

public class Inventory {

    private Handler handler;

    // todo : ADJUST INVENTORY SCREEN
     // TODO : ADD INVENTORY ITEMS ONE BY ONE TO ASSETS AND CREATE STATIC CLASSES
    // TODO : FOR LEVEL GENERATION THEY NEED ID NUMBERS

    // todo : inventory variable
    private boolean active =  false;
    private boolean isArmed = false;
    private ArrayList<Item> inventoryItems;

    // todo : inventory variables
    private int inventoryY;
    private int inventoryX;
    private int inventoryHeight = 568;
    private int inventoryWidth = 864;
    private int inventoryCropX;
    private int inventoryCropY;
    private int inventoryTopLeftX = 50;
    private int inventoryTopLeftY = 40;
    private int inventoryXCenter = 150;
    private int inventorYCenter = 240;
    private int inventoryHighY = 140; // 370
    private int inventoryHighX = 370;
    private int inventoryListSpacing = 32;
    private int selectedItem = 0;
    private int imagePreviewX = 0;
    private int imagePreviewY = 0;
    private int imageTotalX = 0;
    private int imageTotalY = 0;

    //private Rectangle inventoryScreenCrop;


    public Inventory(Handler handler) {
        this.handler = handler;
        inventoryItems = new ArrayList<Item>();
        // todo : test code
//       addItem(Item.pickAx.createNew(3));
//        addItem(Item.woodShield.createNew(3));
//        addItem(Item.woodAx.createNew(3));
//        addItem(Item.pickAx.createNew(3));
//        addItem(Item.littleSword.createNew(3));
//        addItem(Item.pickAx.createNew(3));



    }
    // todo : main methods
    public void tick () {
        if (handler.getKeyManager().keyJustPressed(KeyEvent.VK_E))
            active = !active;
        if (!active)
            return;
        if (handler.getKeyManager().keyJustPressed(KeyEvent.VK_W))
            selectedItem--;
        if (handler.getKeyManager().keyJustPressed(KeyEvent.VK_S))
            selectedItem++;

        if (selectedItem < 0)
            selectedItem = inventoryItems.size() - 1;
        else if (selectedItem >= inventoryItems.size())
            selectedItem = 0;

        // todo : test inventory code
//        System.out.println("INVENTORY:");
//        for (Item i : inventoryItems){
//            System.out.println(i.getName() + " " + i.getCount());
//        }
    }

    // getter and setter for active



    public void render(Graphics g) {
        if (!active)
            return;

        g.drawImage(Assets.mySecondInventoryScreen, 0, 0, inventoryWidth, inventoryHeight, null);

        int len = inventoryItems.size();
        if (len == 0)
            return ;

        for (int i = -8; i < 17; i++) { // -5 , 6
            if (selectedItem + i < 0 || selectedItem + i >= len)
                continue;
            if ( i == 0){
            Text.drawString(g, " > " +  inventoryItems.get(selectedItem + i).getName() + " < ", inventoryXCenter, inventorYCenter + i * inventoryListSpacing, false, Color.YELLOW, font_28) ;
             } else {
                Text.drawString(g,inventoryItems.get(selectedItem + i).getName(), inventoryXCenter, inventorYCenter + i * inventoryListSpacing, false, Color.WHITE, font_28) ;

            }


        }
// item image
        Item item = inventoryItems.get(selectedItem);
        g.drawImage(item.getTexture(), 57, 64, 64, 64, null);
        Text.drawString(g, Integer.toString(item.getCount()), 62, 148, false, Color.WHITE, font_28 );
        // todo render text test
        Text.drawString(g, " Menu : ", inventoryTopLeftX,inventoryTopLeftY, false, Color.WHITE, Assets.font_40 );

    }

    // todo : getters and setters


    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isArmed() {
        return isArmed;
    }

    public void setArmed(boolean armed) {
        isArmed = armed;
    }

    public ArrayList<Item> getInventoryItems() {
        return inventoryItems;
    }

    public void setInventoryItems(ArrayList<Item> inventoryItems) {
        this.inventoryItems = inventoryItems;
    }

    public int getInventoryCropX() {
        return inventoryCropX;
    }

    public void setInventoryCropX(int inventoryCropX) {
        this.inventoryCropX = inventoryCropX;
    }

    public int getInventoryCropY() {
        return inventoryCropY;
    }

    public void setInventoryCropY(int inventoryCropY) {
        this.inventoryCropY = inventoryCropY;
    }


    // todo : Inventory methods

    public void addItem(Item item) {
        for (Item i : inventoryItems){
            if (i.getId() == item.getId()) {
                i.setCount(i.getCount() + item.getCount());
                return;
            }
        }
        inventoryItems.add(item);
    }

    public Handler getHandler() {
        return handler;
    }

    public void setHandler(Handler handler) {
        this.handler = handler;
    }

    public int getInventoryY() {
        return inventoryY;
    }

    public void setInventoryY(int inventoryY) {
        this.inventoryY = inventoryY;
    }

    public int getInventoryX() {
        return inventoryX;
    }

    public void setInventoryX(int inventoryX) {
        this.inventoryX = inventoryX;
    }

    public int getInventoryHeight() {
        return inventoryHeight;
    }

    public void setInventoryHeight(int inventoryHeight) {
        this.inventoryHeight = inventoryHeight;
    }

    public int getInventoryWidth() {
        return inventoryWidth;
    }

    public void setInventoryWidth(int inventoryWidth) {
        this.inventoryWidth = inventoryWidth;
    }
}

 */