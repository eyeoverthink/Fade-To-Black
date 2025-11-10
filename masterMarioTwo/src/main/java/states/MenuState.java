package states;

public class MenuState {
}


/*
import com.eyeoverthink.Game;
import com.eyeoverthink.Handler;
import com.eyeoverthink.gfx.Assets;
import com.eyeoverthink.ui.ClickListener;
import com.eyeoverthink.ui.UIImageButton;
import com.eyeoverthink.ui.UIManager;

import java.awt.*;

public class MenuState extends State{

    private UIManager uiManager;

    public MenuState(Handler handler) {
        super(handler);
        uiManager = new UIManager(handler);
        handler.getMouseManager().setUiManager(uiManager);
        // todo : here we create a click listener instance on the fly
        uiManager.addObject(new UIImageButton(112, 200, 256, 64, Assets.btn_start, new ClickListener() {
            @Override
            public void onClick() {
                handler.getMouseManager().setUiManager(null);
                // todo : when the button is pressed start game - change State to game state
                State.setState(handler.getGame().gameState);

            }
        }));

    }


    @Override
    public void tick() {
        uiManager.tick();
        handler.getMouseManager().setUiManager(null);
        State.setState(handler.getGame().gameState);



    }

    @Override
    public void render(Graphics g) {

        /* todo : this is my hovering square
         g.setColor(Color.RED);
         g.fillRect(handler.getMouseManager().getMouseX(),handler.getMouseManager().getMouseY(), 8, 8);


        uiManager.render(g);
                }
                }

 */