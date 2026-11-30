package nl.saxion.game.yourgamename;

import com.badlogic.gdx.Input;
import nl.saxion.game.Managers.NPCManager;
import nl.saxion.game.Objects.Box;
import nl.saxion.game.ContextClasses.DrawingMainWindowContext;
import nl.saxion.game.DrawingClasses.DrawMainWindow;
import nl.saxion.game.Objects.NPC;
import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

import java.io.FileNotFoundException;
import java.util.Arrays;


public class YourGameScreen extends ScalableGameScreen {
    String randomBoxColor = "violet-500";
    String randomBackgroundColor = "black";
    Box centeredBox = new Box(400,400);
    NPCManager npcManager = new NPCManager();


    public YourGameScreen() throws FileNotFoundException {
        super(1280, 720);
    }

    @Override
    public void show() {
        randomBoxColor = getRandomColor();

    }

    @Override
    public void render(float delta) {
        super.render(delta);
        npcManager.show();


        // Calculate where the box would be (we draw it in the center of the world)
        float boxX = getWorldWidth() / 2 - centeredBox.getWidth() / 2;
        float boxY = getWorldHeight() / 2 - centeredBox.getHeight() / 2;

        if (GameApp.isButtonJustPressed(Input.Buttons.LEFT)) {
            float mouseX = getMouseX();
            float mouseY = getMouseY();

            if (mouseX > boxX && mouseX < boxX + centeredBox.getWidth() && mouseY > boxY && mouseY < boxY + centeredBox.getHeight()) {
                // If we pressed the box, then change the color of the box
                randomBoxColor = getRandomColor();
            } else {
                // Otherwise change the color of the background
                randomBackgroundColor = getRandomColor();
            }
        }

        // Draw elements
        DrawMainWindow DWW = new DrawMainWindow();

        DWW.draw(new DrawingMainWindowContext(getWorldWidth(),getWorldHeight(),centeredBox, randomBackgroundColor, randomBoxColor));



    }

    private String getRandomColor() {
        int randomIndex = (int)GameApp.random(0, GameApp.getAllColors().length-1);
        return GameApp.getAllColors()[randomIndex];
    }

    @Override
    public void hide() {

    }
}
