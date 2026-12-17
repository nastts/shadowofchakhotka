package nl.saxion.game.Screens.Inspect;

import nl.saxion.game.Managers.InterfaceStateMachine;
import nl.saxion.game.Managers.NPCCreator;
import nl.saxion.gameapp.GameApp;

import java.io.FileNotFoundException;

public class BodyInspection extends Inspect {
    public BodyInspection(InterfaceStateMachine interfaceStateMachine, NPCCreator npcManager) throws FileNotFoundException {
        super(interfaceStateMachine);
        this.npcCreator = npcManager;
    }

    NPCCreator npcCreator;

    @Override
    public void render(float delta) {
        super.render(delta);

        //when there are assets, drawing class will be added, now only placeholder
        GameApp.startSpriteRendering();
        GameApp.drawTextCentered("basic", "Body inspection is open", getWorldWidth()/2, getWorldHeight() - 200, "white");
        GameApp.endSpriteRendering();
    }
}
