package nl.saxion.game.Screens.Inspect;

import com.badlogic.gdx.Input;
import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

import java.io.FileNotFoundException;

public class BodyInspectionScreen extends ScalableGameScreen {
    public BodyInspectionScreen() throws FileNotFoundException {
        super(1280, 720);
    }
    public boolean isUsed = false;
    public boolean isOpen = false;

    public void resetInspection(){
        isUsed = false;
        isOpen = false;
    }

    public boolean openInspectWindow(){
        if (!isUsed && !isOpen){
            //open window of the inspection
            isOpen = true;
            isUsed = true;
            return true;
        }else{
            return false;
        }
    }

    public boolean closeInspectWindow(){
        if (isOpen){
            //open window
            isOpen = false;
            isUsed = true;
            return true;
        }else{
            return false;
        }
    }

    public void endInspection(){
        if (closeInspectWindow()){
            //go back to the main menu, this option becomes unavailable
            GameApp.switchScreen("YourGameScreen");
        }
    }
    @Override
    public void show() {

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
    public void hide() {

    }
}
