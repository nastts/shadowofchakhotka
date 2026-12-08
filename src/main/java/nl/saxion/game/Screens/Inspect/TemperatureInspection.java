package nl.saxion.game.Screens.Inspect;

import nl.saxion.game.ContextClasses.DrawingTemperatureInspectionContext;
import nl.saxion.game.DrawingClasses.DrawTemperatureInspection;
import nl.saxion.game.Managers.NPCManager;
import nl.saxion.gameapp.GameApp;

import java.io.FileNotFoundException;

import static nl.saxion.gameapp.GameApp.getWorldHeight;
import static nl.saxion.gameapp.GameApp.getWorldWidth;

public class TemperatureInspection extends Inspect{
    public TemperatureInspection() throws FileNotFoundException {
        super();
    }

    public void startTemperatureInspection(){
        if (openInspectWindow()){
            //the main functionality:
            //show the body of a person or change the window to the inspection
            GameApp.switchScreen("TemperatureInspectionScreen");
        }else{
            //idk now what we are going to place there
        }
    }
    @Override
    public void render(float delta) {
        super.render(delta);

        //when there are assets, drawing class will be added, now only placeholder
        GameApp.startSpriteRendering();
        GameApp.drawTextCentered("basic", "temperature Inspection is open", getWorldWidth()/2, getWorldHeight() - 200, "white");
        GameApp.endSpriteRendering();
    }
}
