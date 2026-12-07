package nl.saxion.game.Screens.Inspect;

import nl.saxion.game.ContextClasses.DrawingTemperatureInspectionContext;
import nl.saxion.game.DrawingClasses.DrawTemperatureInspection;
import nl.saxion.game.Managers.NPCManager;
import static nl.saxion.gameapp.GameApp.getWorldHeight;
import static nl.saxion.gameapp.GameApp.getWorldWidth;

public class TemperatureInspection extends Inspect{

    public boolean isShowed = false;
    public boolean isUsed = false;

    public void startTemperatureInspection(NPCManager npcManager, float temperatureInspectButtonX, float temperatureInspectButtonY){
        if (!isUsed){
            isShowed = true;
            DrawTemperatureInspection DTI = new DrawTemperatureInspection();
            DTI.draw(new DrawingTemperatureInspectionContext(getWorldWidth(), getWorldHeight(), "basic", String.valueOf(npcManager.getCurrentNPC().getTemperature()), temperatureInspectButtonX, temperatureInspectButtonY,"yellow-300"));
        }
    }
}
