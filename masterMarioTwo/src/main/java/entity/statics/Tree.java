package entity.statics;

public class Tree {
}


/*
public class Tree extends StaticEntity{
    public Tree(Handler handler, float x, float y) {
        super(handler, x, y, Tile.TILE_WIDTH, Tile.TILE_HEIGHT * 2);

        bounds.x = 10;
        bounds.y = (int) (height / 1.5f);
        bounds.width = width - 20;
        bounds.height = (int)(height - height / 1.5f);
    }

    @Override
    public void die() {
        handler.getWorld().getItemManager().addItem(Item.wood.createNew((int)x, (int)y));
    }

    @Override
    public void tick() {

    }

    @Override
    public void render(Graphics g) {
        g.drawImage(Assets.bigTreeFull, (int) (x - handler.getGameCamera().getXOffset()),
        (int) (y - handler.getGameCamera().getYOffset()), width, height, null);
    }


}

 */