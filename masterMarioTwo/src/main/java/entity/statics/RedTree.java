package entity.statics;

public class RedTree {
}


/*

    public class RedTree extends StaticEntity{
        public RedTree(Handler handler, float x, float y) {
            super(handler, x, y, Tile.TILE_WIDTH, Tile.TILE_HEIGHT * 2);

            bounds.x = 10;
            bounds.y = (int) (height / 1.5f);
            bounds.width = width - 20;
            bounds.height = (int)(height - height / 1.5f);
        }


        @Override
        public void die() {
            handler.getWorld().getItemManager().addItem(Item.pickAx.createNew((int)x, (int)y));
        }

        @Override
        public void tick() {

        }

        @Override
        public void render(Graphics g) {
            g.drawImage(Assets.redTreeFull, (int) (x - handler.getGameCamera().getXOffset()),
                    (int) (y - handler.getGameCamera().getYOffset()), width, height, null);
        }


    }



 */