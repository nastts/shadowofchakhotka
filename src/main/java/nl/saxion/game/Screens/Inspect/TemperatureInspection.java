package nl.saxion.game.Screens.Inspect;

import com.badlogic.gdx.Input;
import nl.saxion.game.ContextClasses.DrawingTemperatureInspectionContext;
import nl.saxion.game.DrawingClasses.DrawTemperatureInspection;
import nl.saxion.game.Managers.*;
import nl.saxion.game.Objects.UI_Objects.Rectangle;
import nl.saxion.gameapp.GameApp;

import java.io.FileNotFoundException;

public class TemperatureInspection extends Inspect{
    public TemperatureInspection(InterfaceStateMachine interfaceStateMachine) throws FileNotFoundException {
        super(interfaceStateMachine);
    }

    //objects
    Rectangle temperatureInspectButton = new Rectangle(INSPECTION_BUTTON_X,
            INSPECTION_BUTTON_Y,
            INSPECTION_BUTTON_SIZE,
            INSPECTION_BUTTON_SIZE,
            INSPECTION_BUTTON_COLOR,
            null
    );
    NPCManager npcManager;

    //variables to change and display temperature
    String currentTemperature = "0.0";
    String temperatureForWaitingDots = "...";
    String temperatureForWaitingNothing = "";


    float temperatureX = temperatureInspectButton.x + temperatureInspectButton.width / 2;
    float temperatureY = temperatureInspectButton.y + temperatureInspectButton.height / 2;

    //drawing temperature context
    DrawTemperatureInspection DTI = new DrawTemperatureInspection();
    DrawingTemperatureInspectionContext DTIC = new DrawingTemperatureInspectionContext(
            WORLD_WIDTH,
            WORLD_HEIGHT,
            FONT,
            currentTemperature,
            temperatureX,
            temperatureY,
            "yellow-300", temperatureInspectButton
    );

    public void startTemperatureInspection(NPCManager npcManager){
        this.npcManager = npcManager;
        if (openInspectWindow()){
            GameApp.switchScreen("TemperatureInspectionScreen");
        }
    }

    @Override
    public void render(float delta) {
        super.render(delta);

        float mouseX = getMouseX();
        float mouseY = getMouseY();
        temperatureX = mouseX;
        temperatureY = mouseY; //to move temperature as the button is moved

        DTI.drawButton(
                new DrawingTemperatureInspectionContext(
                        WORLD_WIDTH,
                        WORLD_HEIGHT,
                        FONT,
                        currentTemperature,
                        INSPECTION_BUTTON_X,
                        INSPECTION_BUTTON_Y,
                        "white", temperatureInspectButton
                )
        );
        DTI.drawTemperature(DTIC);

        if (GameApp.isButtonPressed(Input.Buttons.LEFT)) {
            if ((mouseX >= temperatureInspectButton.x && mouseX <= temperatureInspectButton.x + temperatureInspectButton.width) && (mouseY >= temperatureInspectButton.y && mouseY <= temperatureInspectButton.y + temperatureInspectButton.height)) {
                //change button coordinates
                temperatureInspectButton.x = mouseX - temperatureInspectButton.width / 2;
                temperatureInspectButton.y = mouseY - temperatureInspectButton.height / 2;

                //change temperature coordinates
                DTIC.x = temperatureInspectButton.x + temperatureInspectButton.width / 2;
                DTIC.y = temperatureInspectButton.y + temperatureInspectButton.height / 2;

                elapsedTime += delta;
                System.out.println(elapsedTime);

                if (elapsedTime >= spawnInterval){
                    DTIC.text = String.valueOf(npcManager.getCurrentNPC().getTemperature());
                }else if (elapsedTime % 2f < 1f){
                    DTIC.text = temperatureForWaitingNothing;
                }else{
                    DTIC.text = temperatureForWaitingDots;
                }
            }
        }else {
            //changing everything back
            temperatureInspectButton.x = INSPECTION_BUTTON_X;
            temperatureInspectButton.y = INSPECTION_BUTTON_Y;
            DTIC.x = temperatureInspectButton.x + temperatureInspectButton.width / 2;
            DTIC.y = temperatureInspectButton.y + temperatureInspectButton.height / 2;
            DTIC.text = currentTemperature;
            elapsedTime = 0f;
        }
    }

}
