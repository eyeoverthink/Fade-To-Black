package scenes;

import eyeoverthink.GameObject;
import eyeoverthink.Transform;

import java.util.ArrayList;
import java.util.List;

public class Scene {

    private SceneInitializer sceneInitializer;
    private List<GameObject> gameObjects;
    private List<GameObject> pendingObjects;
    private boolean isRunning;

    public Scene(SceneInitializer sceneInitializer) {
        this.sceneInitializer = sceneInitializer;
        this.gameObjects = new ArrayList<>();
        this.pendingObjects = new ArrayList<>();
        this.isRunning = false;
    }

    public void init() {
        this.sceneInitializer.loadResources(this);
        this.sceneInitializer.init(this);
    }

    public void start() {
        for (GameObject go : gameObjects) {
            go.start();
        }
        isRunning = true;
    }

    public void addGameObjectToScene(GameObject go) {
        if (!isRunning) {
            gameObjects.add(go);
        } else {
            pendingObjects.add(go);
        }
    }

    public void destroy() {
        for (GameObject go : gameObjects) {
            go.destroy();
        }
    }

    public List<GameObject> getGameObjects() {
        return this.gameObjects;
    }

    public void editorUpdate(float dt) {
        for (GameObject go : gameObjects) {
            go.editorUpdate(dt);
        }

        for (GameObject go : pendingObjects) {
            gameObjects.add(go);
            go.start();
        }
        pendingObjects.clear();
    }

    public void update(float dt) {
        for (GameObject go : gameObjects) {
            go.update(dt);
        }

        for (GameObject go : pendingObjects) {
            gameObjects.add(go);
            go.start();
        }
        pendingObjects.clear();
    }

    public void render() {
        // Basic rendering - just call update for now
        // In a full implementation, this would render all game objects
    }

    public void camera() {
        // Placeholder for camera system
    }

    public void imgui() {
        this.sceneInitializer.imgui();
    }

    public GameObject createGameObject(String name) {
        GameObject go = new GameObject(name);
        go.addComponent(new Transform());
        go.transform = go.getComponent(Transform.class);
        return go;
    }
}