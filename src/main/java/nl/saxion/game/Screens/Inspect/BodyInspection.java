package nl.saxion.game.Screens.Inspect;

import nl.saxion.game.Managers.InterfaceStateMachine;
import nl.saxion.gameapp.GameApp;

import java.io.FileNotFoundException;

public class BodyInspection extends Inspect {
    public BodyInspection(InterfaceStateMachine interfaceStateMachine) throws FileNotFoundException {
        super(interfaceStateMachine);
    }

    public void startBodyInspection(){
        if (openInspectWindow()){
            //show the body of a person or change the window to the inspection
            GameApp.switchScreen("BodyInspectionScreen");
        }else{
            //idk now what we are going to place there
        }
    }

    @Override
    public void render(float delta) {
        super.render(delta);

        //when there are assets, drawing class will be added, now only placeholder
        GameApp.startSpriteRendering();
        GameApp.drawTextCentered("basic", "Body inspection is open", getWorldWidth()/2, getWorldHeight() - 200, "white");
        GameApp.endSpriteRendering();
    }
}
