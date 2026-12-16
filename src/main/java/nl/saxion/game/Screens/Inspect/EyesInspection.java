package nl.saxion.game.Screens.Inspect;

import com.badlogic.gdx.Input;
import nl.saxion.game.ContextClasses.DrawingEyesInspectionContext;
import nl.saxion.game.DrawingClasses.DrawEyeInspection;
import nl.saxion.game.Managers.*;
import nl.saxion.game.Objects.UI_Objects.Rectangle;
import nl.saxion.gameapp.GameApp;

import java.io.FileNotFoundException;

public class EyesInspection extends Inspect{
    public EyesInspection(InterfaceStateMachine interfaceStateMachine) throws FileNotFoundException {
        super(interfaceStateMachine);
    }

    public final float INSPECTION_BUTTON_LIGHT_X = 200;
    public final float INSPECTION_BUTTON_LIGHT_Y = 100;
    public final float INSPECTION_BUTTON_LIGHT_SIZE = 100;

    NPCManager npcManager;
    Rectangle eyeInspectionButton = new Rectangle(INSPECTION_BUTTON_X,
            INSPECTION_BUTTON_Y,
            INSPECTION_BUTTON_SIZE,
            INSPECTION_BUTTON_SIZE,
            INSPECTION_BUTTON_COLOR,
            null
    );
    Rectangle eyeInspectionLight = new Rectangle(INSPECTION_BUTTON_LIGHT_X,
            INSPECTION_BUTTON_LIGHT_Y,
            INSPECTION_BUTTON_LIGHT_SIZE,
            INSPECTION_BUTTON_LIGHT_SIZE,
            "yellow-300",
            null
    );

    DrawEyeInspection DEI = new DrawEyeInspection();
    DrawingEyesInspectionContext DEIC = new DrawingEyesInspectionContext(
            WORLD_WIDTH,
            WORLD_HEIGHT,
            eyeInspectionButton,
            eyeInspectionLight
    );



    public void startEyesInspection(NPCManager npcManager){
        this.npcManager = npcManager;
        if (openInspectWindow()){
            GameApp.switchScreen("EyesInspectionScreen");
        }
    }

    @Override
    public void render(float delta) {
        super.render(delta);
        float mouseX = getMouseX();
        float mouseY = getMouseY();

        DEI.drawButton(DEIC);

        if (GameApp.isButtonPressed(Input.Buttons.LEFT)) {
            if ((mouseX >= eyeInspectionButton.x && mouseX <= eyeInspectionButton.x + eyeInspectionButton.width) && (mouseY >= eyeInspectionButton.y && mouseY <= eyeInspectionButton.y + eyeInspectionButton.height)) {

                DEI.drawLight(DEIC);

                //change button coordinates
                eyeInspectionButton.x = mouseX - eyeInspectionButton.width / 2;
                eyeInspectionButton.y = mouseY - eyeInspectionButton.height / 2;
                eyeInspectionLight.x = eyeInspectionButton.x + eyeInspectionButton.width;
                eyeInspectionLight.y = eyeInspectionButton.y;
            }
        }else{
            eyeInspectionButton.x = INSPECTION_BUTTON_X;
            eyeInspectionButton.y = INSPECTION_BUTTON_Y;
            eyeInspectionLight.x = INSPECTION_BUTTON_LIGHT_X;
            eyeInspectionLight.y = INSPECTION_BUTTON_LIGHT_Y;
        }
    }
}
