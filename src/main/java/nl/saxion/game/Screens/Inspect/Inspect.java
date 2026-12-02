package nl.saxion.game.Screens.Inspect;

import com.badlogic.gdx.Input;
import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

import java.io.FileNotFoundException;

public class Inspect extends ScalableGameScreen {
    public Inspect() throws FileNotFoundException {
        super(1280, 720);
    }

    public boolean isUsed;
    public boolean isOpen;

    //the function is called when a new person comes and it resets all inspects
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
            //idk change the button to show unavailability
            return false;
        }
    }

    public boolean closeInspectWindow(){
        if (isOpen){
            //open window
            isOpen = false;
            return true;
        }else{
            //idk change the button to show unavailability
            return false;
        }
    }

    public void endInspection(){
        if (closeInspectWindow()){
            //the main functionality
            //go back to the main menu, this option becomes unavailable
            GameApp.switchScreen("YourGameScreen");
        }else{
            //idk now what we are going to place there
        }
    }

    @Override
    public void show() {
        GameApp.addFont("basic", "fonts/basic.ttf", 100); //font placeholder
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
        GameApp.disposeFont("basic");

    }
}

