package tiles;

public class SwimmingPool {
}


/*

import com.eyeoverthink.Handler;
import com.eyeoverthink.entity.statics.StaticEntity;
import com.eyeoverthink.gfx.Assets;
import com.eyeoverthink.tiles.Tile;

import java.awt.*;




public class SwimmingPoolOne extends StaticEntity {
    public SwimmingPoolOne(Handler handler, float x, float y) {
        super(handler, x, y, Tile.TILE_WIDTH * 6 , Tile.TILE_HEIGHT * 6);

        bounds.x = 10;
        bounds.y = (int) (height / 1.5f);
        bounds.width = width / 2;
        bounds.height = (int)(height - height / 0.5f);
    }


    @Override
    public void die() {

    }

    @Override
    public void tick() {

    }

    @Override
    public void render(Graphics g) {
        g.drawImage(Assets.swimmingPoolOne, (int) (x - handler.getGameCamera().getXOffset()),
                (int) (y - handler.getGameCamera().getYOffset()), width, height, null);
    }


}


 */