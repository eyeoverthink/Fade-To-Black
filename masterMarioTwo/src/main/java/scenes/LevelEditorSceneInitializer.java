package scenes;

import components.*;
import eyeoverthink.*;
import org.joml.Vector2f;

public class LevelEditorSceneInitializer extends SceneInitializer {

    private GameObject levelEditorStuff;

    public LevelEditorSceneInitializer() {

    }

    @Override
    public void init(Scene scene) {
        // Create a simple test object to verify the scene system works
        levelEditorStuff = scene.createGameObject("TestObject");
        levelEditorStuff.addComponent(new Transform());
        scene.addGameObjectToScene(levelEditorStuff);

        System.out.println("LevelEditorSceneInitializer: Scene initialized with test object!");
    }

    @Override
    public void loadResources(Scene scene) {
        // Skip asset loading for now to avoid dependencies
        System.out.println("LevelEditorSceneInitializer: Skipping asset loading for minimal test");
    }

    @Override
    public void imgui() {
        // Skip ImGui for now
    }
}