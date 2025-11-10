package input;

public class MouseManager {
}


/*

import com.eyeoverthink.ui.UIManager;
import org.joml.Vector2f;
import org.w3c.dom.events.Event;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class MouseManager implements MouseListener, MouseMotionListener {

    private boolean leftPressed, rightPressed, mouseDragged, controlPressed;
    private int mouseX, mouseY, mousePosX, mousePosY, mousePos, mousePos2, mouseNow;
    private float debounce = 0.02f;
    private float deBounceTime = debounce;
    private static float currentTime = System.currentTimeMillis();
    private UIManager uiManager;


    private float dt = 0.0f;
    //dt = currentTime - System.currentTimeMillis();

    public boolean isLeftPressed() {
        return leftPressed;
    }


    public boolean isRightPressed() {
        return rightPressed;
    }

    public boolean controlPressed() {
        return controlPressed;
    }


    public boolean isMouseDragged() {
        return mouseDragged;
    }


    public UIManager getUiManager() {
        return uiManager;
    }

    public void setUiManager(UIManager uiManager) {
        this.uiManager = uiManager;
    }

    public int getMouseX() {
        return mouseX;
    }


    public int getMouseY() {
        return mouseY;
    }


    public MouseManager() {


    }

    @Override
    public void mouseClicked(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();

    }


    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1) {
            leftPressed = true;
        } else if (e.getButton() == MouseEvent.BUTTON3) {
            rightPressed = true;
        }
        if (uiManager != null) {
            uiManager.onMouseMove(e);
        }

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1) {
            leftPressed = false;
        } else if (e.getButton() == MouseEvent.BUTTON3) {
            rightPressed = false;
        }
        if (uiManager != null) {
            uiManager.onMouseRelease(e);
        }

    }


    @Override
    public void mouseEntered(MouseEvent e) {


    }

    @Override
    public void mouseExited(MouseEvent e) {

    }


    @Override
    public void mouseDragged(MouseEvent e) {


    }

    @Override
    public void mouseMoved(MouseEvent e) {
        //System.out.println(" Mouse moved : " + "x : " + e.getX() + " y :  " + e.getY());
        mouseX = e.getX();
        mouseY = e.getY();
        if (uiManager != null) {
            uiManager.onMouseMove(e);

        }


    }
}

 */