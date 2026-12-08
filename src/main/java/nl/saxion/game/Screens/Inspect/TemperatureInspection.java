package nl.saxion.game.Screens.Inspect;

import com.badlogic.gdx.Input;
import nl.saxion.game.ContextClasses.DrawingTemperatureInspectionContext;
import nl.saxion.game.DrawingClasses.DrawTemperatureInspection;
import nl.saxion.game.Managers.NPCManager;
import nl.saxion.game.Objects.Rectangle;
import nl.saxion.gameapp.GameApp;

import java.io.FileNotFoundException;

public class TemperatureInspection extends Inspect{
    public TemperatureInspection() throws FileNotFoundException {
        super();
    }
    Rectangle temperatureInspectRectangle = new Rectangle(INSPECTION_BUTTON_X, INSPECTION_BUTTON_Y, INSPECTION_BUTTON_SIZE, INSPECTION_BUTTON_SIZE, INSPECTION_BUTTON_COLOR);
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
                        "white", temperatureInspectRectangle
                ));
        if (GameApp.isButtonPressed(Input.Buttons.LEFT)) {
            if ((mouseX >= temperatureInspectRectangle.x && mouseX <= temperatureInspectRectangle.x + temperatureInspectRectangle.width) && (mouseY >= temperatureInspectRectangle.y && mouseY <= temperatureInspectRectangle.y + temperatureInspectRectangle.height)) {
                temperatureInspectRectangle.x = mouseX - temperatureInspectRectangle.width / 2;
                temperatureInspectRectangle.y = mouseY - temperatureInspectRectangle.height / 2;
                if (temperatureInspectRectangle.y > getWorldHeight()/3) {
                    DTI.drawTemperature(
                            new DrawingTemperatureInspectionContext(
                                    getWorldWidth(),
                                    getWorldHeight(),
                                    FONT,
                                    String.valueOf(npcManager.getCurrentNPC().getTemperature()),
                                    temperatureInspectRectangle.x + temperatureInspectRectangle.width / 2,
                                    temperatureInspectRectangle.y + temperatureInspectRectangle.height / 2,
                                    "yellow-300",
                                    temperatureInspectRectangle
                    ));
                }
            }
        }else {
            temperatureInspectRectangle.x = INSPECTION_BUTTON_X;
            temperatureInspectRectangle.y = INSPECTION_BUTTON_Y;
        }
    }

}
