package nl.saxion.game.Managers;

import nl.saxion.game.Screens.Inspect.BodyInspection;
import nl.saxion.game.Screens.Inspect.EyesInspection;
import nl.saxion.game.Screens.Inspect.TemperatureInspection;
import nl.saxion.gameapp.GameApp;

public class InterfaceStateMachine {
    public String currentState = GameState.MENU.screen;

    public String getCurrentState(){
        return currentState;
    }

    public void openGame(){
        if (currentState.equalsIgnoreCase(GameState.MENU.screen)){
            GameApp.switchScreen(GameState.GAME.screen);
            currentState = GameState.GAME.screen;
        }
    }
    public void openSettings(){
        if (currentState.equalsIgnoreCase(GameState.MENU.screen)){
            GameApp.switchScreen(GameState.SETTINGS.screen);
            currentState = GameState.SETTINGS.screen;
        }
    }
    public void closeSettings(){
        if (currentState.equalsIgnoreCase(GameState.SETTINGS.screen)){
            GameApp.switchScreen(GameState.MENU.screen);
            currentState = GameState.MENU.screen;
        }
    }
    public void closeGame(){
        if (currentState.equalsIgnoreCase(GameState.MENU.screen)){
            GameApp.quit();
        }
    }
    public void openBodyInspection(BodyInspection bodyInspection){
        if (currentState.equalsIgnoreCase(GameState.GAME.screen)){
            bodyInspection.startBodyInspection();
            currentState = GameState.BODY_INSPECTION.screen;
        }
    }

    public void openTemperatureInspection(TemperatureInspection temperatureInspection, NPCManager npcManager){
        if (currentState.equalsIgnoreCase(GameState.GAME.screen)){
            temperatureInspection.startTemperatureInspection(npcManager);
            currentState = GameState.TEMPERATURE_INSPECTION.screen;
        }
    }

    public void openEyesInspection(EyesInspection eyesInspection, NPCManager npcManager){
        if (currentState.equalsIgnoreCase(GameState.GAME.screen)){
            eyesInspection.startEyesInspection(npcManager);
            currentState = GameState.EYES_INSPECTION.screen;
        }
    }

    public void closeInspection(){
        if (
                currentState.equalsIgnoreCase(GameState.BODY_INSPECTION.screen) ||
                currentState.equalsIgnoreCase(GameState.TEMPERATURE_INSPECTION.screen)||
                currentState.equalsIgnoreCase(GameState.EYES_INSPECTION.screen)
        ){
            GameApp.switchScreen(GameState.GAME.screen);
            currentState = GameState.GAME.screen;
        }
    }
}

enum GameState{
    MENU("MainMenuScreen"),
    GAME("YourGameScreen"),
    SETTINGS("SettingsScreen"),
    TEMPERATURE_INSPECTION("TemperatureInspectionScreen"),
    EYES_INSPECTION("EyesInspectionScreen"),
    BODY_INSPECTION("BodyInspectionScreen");
    //PAUSE(""),

    public final String screen;

    GameState(String screen){
        this.screen = screen;
    }
}
