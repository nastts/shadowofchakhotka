package nl.saxion.game.Screens.Inspect;

import com.badlogic.gdx.Input;
import nl.saxion.game.ContextClasses.DrawingTemperatureInspectionContext;
import nl.saxion.game.DrawingClasses.DrawTemperatureInspection;
import nl.saxion.game.Managers.NPCManager;
import nl.saxion.game.Objects.Button;
import nl.saxion.gameapp.GameApp;

import java.io.FileNotFoundException;

public class TemperatureInspection extends Inspect{
    public TemperatureInspection() throws FileNotFoundException {
        super();
    }
    Button temperatureInspectButton = new Button(INSPECTION_BUTTON_X, INSPECTION_BUTTON_Y, INSPECTION_BUTTON_SIZE, INSPECTION_BUTTON_SIZE, INSPECTION_BUTTON_COLOR);
    NPCManager npcManager;

    public void startTemperatureInspection(NPCManager npcManager){
        this.npcManager = npcManager;
        if (openInspectWindow()){
            GameApp.switchScreen("TemperatureInspectionScreen");
        }
    }
    @Override
    public void render(float delta) {
        super.render(delta);
        DrawTemperatureInspection DTI = new DrawTemperatureInspection();
        float mouseX = getMouseX();
        float mouseY = getMouseY();

        DTI.drawButton(
                new DrawingTemperatureInspectionContext(
                        getWorldWidth(),
                        getWorldHeight(),
                        "basic",
                        "0.0",
                        getWorldWidth()/2,
                        getWorldHeight() - 200,
                        "white", temperatureInspectButton
                ));
        if (GameApp.isButtonPressed(Input.Buttons.LEFT)) {
            if ((mouseX >= temperatureInspectButton.x && mouseX <= temperatureInspectButton.x + temperatureInspectButton.width) && (mouseY >= temperatureInspectButton.y && mouseY <= temperatureInspectButton.y + temperatureInspectButton.height)) {
                temperatureInspectButton.x = mouseX - temperatureInspectButton.width / 2;
                temperatureInspectButton.y = mouseY - temperatureInspectButton.height / 2;
                if (temperatureInspectButton.y > getWorldHeight()/3) {
                    DTI.drawTemperature(
                            new DrawingTemperatureInspectionContext(
                                    getWorldWidth(),
                                    getWorldHeight(),
                                    FONT,
                                    String.valueOf(npcManager.getCurrentNPC().getTemperature()),
                                    temperatureInspectButton.x + temperatureInspectButton.width / 2,
                                    temperatureInspectButton.y + temperatureInspectButton.height / 2,
                                    "yellow-300",
                                    temperatureInspectButton
                    ));
                }
            }
        }else {
            temperatureInspectButton.x = INSPECTION_BUTTON_X;
            temperatureInspectButton.y = INSPECTION_BUTTON_Y;
        }
    }

}
