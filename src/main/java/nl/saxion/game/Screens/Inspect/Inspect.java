package nl.saxion.game.Screens.Inspect;

import com.badlogic.gdx.Input;
import nl.saxion.game.Managers.InterfaceStateMachine;
import nl.saxion.game.Managers.NPCCreator;
import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

import java.io.FileNotFoundException;

public class Inspect extends ScalableGameScreen {

    public Inspect(InterfaceStateMachine interfaceStateMachine) throws FileNotFoundException {
        super(1280, 720);
        this.interfaceStateMachine = interfaceStateMachine;
    }

    //timer
    public float elapsedTime = 0f;
    public final float spawnInterval = 3f;

    public final float WORLD_WIDTH = getWorldWidth();
    public final float WORLD_HEIGHT = getWorldHeight();
    public final float INSPECTION_BUTTON_X = 100;
    public final float INSPECTION_BUTTON_Y = 100;
    public final float INSPECTION_BUTTON_SIZE = 100;
    public final String INSPECTION_BUTTON_COLOR = "sky-500";
    public final String FONT = "basic";

    public boolean isUsed = false;
    public boolean isOpen = false;

    InterfaceStateMachine interfaceStateMachine;

    public void resetInspection(){
        isUsed = false;
        isOpen = false;
        elapsedTime = 0f;
    }

    public boolean openInspectWindow(){
        if (!isUsed && !isOpen){
            isOpen = true;
            isUsed = true;
            return true;
        }else{
            return false;
        }
    }

    public boolean closeInspectWindow(){
        if (isOpen){
            isOpen = false;
            return true;
        }else{
            return false;
        }
    }

    public void endInspection(){
        if (closeInspectWindow()){
            interfaceStateMachine.closeInspection();
        }
    }

    @Override
    public void render(float delta) {
        super.render(delta);

        //placeholder variables
        float x = getWorldWidth() - 100;
        float y = getWorldHeight() - 100;
        float size = 100;

        if (GameApp.isButtonJustPressed(Input.Buttons.LEFT)) {
            float mouseX = getMouseX();
            float mouseY = getMouseY();

            if ((mouseX >= x && mouseX <= x + size) && (mouseY >= y && mouseY <= y + size)){
                endInspection();
            }
        }

        GameApp.clearScreen("black");
        GameApp.startShapeRenderingFilled();
        GameApp.drawRect(x, y, size, size, "red-500");
        GameApp.endShapeRendering();
    }

    @Override
    public void show() {}

    @Override
    public void hide() {}
}

