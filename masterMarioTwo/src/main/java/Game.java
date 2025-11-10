public class Game {
}


/*
import com.eyeoverthink.gfx.Assets;

import com.eyeoverthink.gfx.GameCamera;
import com.eyeoverthink.input.KeyManager;

import com.eyeoverthink.input.MouseManager;
import com.eyeoverthink.states.*;
import display.Display;


import java.awt.*;
import java.awt.image.BufferStrategy;

public class Game implements Runnable {


    //  TODO This is our Main game structure page. It will maintain the structure of our Game - and game state


    private Display display;
    private int width, height;
    public String title;

    //public int dt = 0;

    private Thread thread;

    private BufferStrategy bs;
    private Graphics g;

    // states

    public GameState gameState;
    public MenuState menuState;
    public PlayerState playerState;
    public SettingsState settingsState;

    // Our Key input

    private KeyManager keyManager;
    private MouseManager mouseManager;

    // Camera

    private GameCamera gameCamera;

    // Handler

    private Handler handler;



    private boolean running = false;


    public Game(String title, int width, int height) {
        this.width = width;
        this.height = height;
        this.title = title;
        keyManager = new KeyManager();
        mouseManager = new MouseManager();


    }



    private void init() {
        display = new Display(title, width, height);
        // key listener added to our game
        display.getFrame().addKeyListener(keyManager);
        // mouse listener added to our jframe
        //display.getFrame().addMouseListener(mouseManager);
        //display.getFrame().addMouseMotionListener(mouseManager);
        // mouse listener now added to Jframe and our Canvas
        display.getCanvas().addMouseListener(mouseManager);
        display.getCanvas().addMouseMotionListener(mouseManager);
        Assets.init();
        handler = new Handler(this);
        gameCamera = new GameCamera(handler, 0, 0);


        // Initialize my states
        gameState = new GameState(handler);
        menuState = new MenuState(handler);
        playerState = new PlayerState(handler);
        settingsState = new SettingsState(handler);

        // set game state ;
       // State.setState(gameState);
        State.setState(menuState);

    }

    private void tick() {
        keyManager.tick();
        if (State.getState() != null)
            State.getState().tick();

    }



    private void render() {
        bs = display.getCanvas().getBufferStrategy();
        if (bs == null){
            display.getCanvas().createBufferStrategy(3);
            return;
        }
        g = bs.getDrawGraphics();
        // here we start drawing test box

        // Must clear screen before draw
        g.clearRect(0, 0, width, height);
        if (State.getState() != null)
            State.getState().render(g);






        // here we end drawing  NECESSARY
        bs.show();
        g.dispose();
        //

    }


    public synchronized void start() {
        if (running) return;
        running = true;
        thread = new Thread(this);
        thread.start();
    }


    public synchronized void stop() {
        running = false;
        if (!running) return;
        try {
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }


    @Override
    public void run() {
        init();

        int fps = 60;
        double timePerTick = 1000000000 / fps; // 1000000000 // 1E9
        double delta = 0;
        long now;
        long lastTime = System.nanoTime();
        long timer = 0;
        int ticks = 0;


        while (running) {
            now = System.nanoTime();
            delta += (now - lastTime) / timePerTick;
            timer += now - lastTime;
            lastTime = now;
            if (delta >= 1) {
                tick();
                render();
                ticks++;
                delta--;
            }
            if (timer >= 1000000000) {
                //System.out.println(" Ticks and Frames : ' " +  ticks);
                ticks = 0;
                timer = 0;
            }
        }
        stop();
    }

    public KeyManager getKeyManager(){
        return keyManager;
    }

    public MouseManager getMouseManager(){return mouseManager; }

    public GameCamera getGameCamera(){
        return gameCamera;
    }

    public int getWidth() {
        return width;
    }


    public int getHeight() {
        return height;
    }



}



 */