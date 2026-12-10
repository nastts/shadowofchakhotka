package nl.saxion.game.Screens.Inspect;

import nl.saxion.game.Objects.NPCPosition;
import nl.saxion.gameapp.GameApp;

import java.io.FileNotFoundException;

public class EyesInspection extends Inspect{
    public EyesInspection() throws FileNotFoundException {
        super();
    }


    public void startEyesInspection(){
        if (openInspectWindow()){
            //show the body of a person or change the window to the inspection
            GameApp.switchScreen("EyesInspectionScreen");
        }
    }


    @Override
    public void render(float delta) {
        super.render(delta);

        //when there are assets, drawing class will be added, now only placeholder
        GameApp.startSpriteRendering();
        GameApp.drawTextCentered("basic", "eye inspection is open", getWorldWidth()/2, getWorldHeight() - 200, "white");
        GameApp.endSpriteRendering();
    }
}
