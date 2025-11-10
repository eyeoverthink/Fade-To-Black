package input;

public class KeyManager {
}


/*
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

// todo :

public class KeyManager implements KeyListener {

    private boolean[] keys, justPressed, cantPress, equipItem;
    public boolean up, down, left, right, escape_key,attackMovingDirection ,shift_key, c_key, attackUp, attackDown, attackLeft, attackRight;


    public KeyManager(){
        keys = new boolean[256];
        justPressed = new boolean[keys.length];
        cantPress = new boolean[keys.length];
        equipItem = new boolean[keys.length];
    }


    @Override
    public void keyTyped(KeyEvent e) {
      //  keys[e.getKeyCode()] = true;

    }

    public void tick(){

        // todo : implementation of inventory
        for (int i = 0; i < keys.length; i++){
            if (cantPress[i] && !keys[i]){
                cantPress[i] = false;
            } else if (justPressed[i]) {
                cantPress[i] = true;
                justPressed[i] = false;
            }
            if (!cantPress[i] && keys[i]) {
                justPressed[i] = true;
            }
        }

        if (keyJustPressed(KeyEvent.VK_E)) {
            System.out.println("Pressed E key : ");
        }

        // todo directions
        up = keys[KeyEvent.VK_UP] || keys[KeyEvent.VK_I] ;
        down = keys[KeyEvent.VK_DOWN] || keys[KeyEvent.VK_K] ;
        left = keys[KeyEvent.VK_LEFT] || keys[KeyEvent.VK_J] ;
        right = keys[KeyEvent.VK_RIGHT]|| keys[KeyEvent.VK_L] ;

        // todo - mele attack commands
        attackUp =keys[KeyEvent.VK_W] ;
        attackDown = keys[KeyEvent.VK_S] ;
        attackLeft = keys[KeyEvent.VK_A] ;
        attackRight = keys[KeyEvent.VK_D] ;
        attackMovingDirection = keys[KeyEvent.VK_Z] || keys[KeyEvent.VK_M];

        // todo : function keys
        escape_key = keys[KeyEvent.VK_ESCAPE];
        shift_key = keys[KeyEvent.VK_SHIFT];
        c_key = keys[KeyEvent.VK_C];
    }

    @Override
    public void keyPressed(KeyEvent e) {

        // error prevention - if the keycode is under zero or higher than what we have - exit
        if (e.getKeyCode() < 0 || e.getKeyCode() >= keys.length)
            return;
        keys[e.getKeyCode()] = true;

    }

    public boolean keyJustPressed(int keyCode){
        if (keyCode < 0 || keyCode >= keys.length){
            return false;
        }
        return justPressed[keyCode];
    }

        @Override
    public void keyReleased(KeyEvent e) {
        keys[e.getKeyCode()] = false;

    }

    public void keyShift(KeyEvent e) {
        keys[e.getKeyCode()] = true;
    }


}

 */