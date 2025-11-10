package items;

public class ItemManager {
}


/*

import com.eyeoverthink.Handler;


// todo : In Our Tile Class is where we add constants for maps

import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;

public class ItemManager {

    private Handler handler;
    private ArrayList<Item> items;

    public ItemManager(Handler handler) {
        this.handler = handler;
        items = new ArrayList<Item>();
    }

    public void tick() {
        Iterator<Item> it = items.iterator();
        while(it.hasNext()){
            Item i = it.next();
            i.tick();
            if (i.isPickedUp())
                it.remove();
        }

    }

// todo : render
    public void render(Graphics g){
        for (Item i : items) {
            i.render(g);
        }
    }

    public void addItem(Item i ) {
        i.setHandler(handler);
        items.add(i);
    }

    // todo : getters and setters

    public Handler getHandler() {
        return handler;
    }

    public void setHandler(Handler handler) {
        this.handler = handler;
    }
}


 */