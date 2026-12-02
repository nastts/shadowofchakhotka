package nl.saxion.game.Screens;
import nl.saxion.game.Managers.DialogueManager;
import nl.saxion.game.Managers.NPCManager;
import com.badlogic.gdx.Input;
import nl.saxion.game.ContextClasses.DrawingMainWindowContext;
import nl.saxion.game.DrawingClasses.DrawMainWindow;
import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

import java.io.FileNotFoundException;

public class YourGameScreen extends ScalableGameScreen {
    private NPCManager npcManager;
    private DialogueManager dialogueManager;
    private boolean encounterStarted = false;

    public YourGameScreen() {
        super(1280, 720);

    }

    @Override
    public void show() {
        GameApp.addFont("basic", "fonts/basic.ttf", 100); //add fonts
        if (dialogueManager == null) {
            dialogueManager = new DialogueManager();
        }

        if (npcManager == null) {
            try {
                npcManager = new NPCManager();
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }

        if (!encounterStarted && npcManager != null) {
            dialogueManager.startEncounter(npcManager.getCurrentNpc());
            encounterStarted = true;
        }
    }

    @Override
    public void render(float delta) {
        super.render(delta);

        if (GameApp.isKeyPressed(Input.Keys.ENTER)){
            GameApp.switchScreen("MainMenuScreen");
        }

        DrawMainWindow DMW = new DrawMainWindow();
        DMW.draw(new DrawingMainWindowContext(getWorldWidth(), getWorldHeight()));
        dialogueManager.startEncounter(npcManager.getCurrentNpc());

    }

    @Override
    public void hide() {
        GameApp.disposeFont("basic");
    }
}
