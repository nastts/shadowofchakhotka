package nl.saxion.game.Managers;

import nl.saxion.game.Screens.Inspect.BodyInspection;
import nl.saxion.game.Screens.Inspect.EyesInspection;
import nl.saxion.game.Screens.Inspect.TemperatureInspection;
import nl.saxion.gameapp.GameApp;

public class InterfaceStateMachine {
    String currentState = GameState.MENU.screen;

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
            currentState = GameState.BODYINSPECTION.screen;
        }
    }

    public void openTemperatureInspection(TemperatureInspection temperatureInspection, NPCManager npcManager){
        if (currentState.equalsIgnoreCase(GameState.GAME.screen)){
            temperatureInspection.startTemperatureInspection(npcManager);
            currentState = GameState.TEMPERATUREINSPECTION.screen;
        }
    }

    public void openEyesInspection(EyesInspection eyesInspection, NPCManager npcManager){
        if (currentState.equalsIgnoreCase(GameState.GAME.screen)){
            eyesInspection.startEyesInspection(npcManager);
            currentState = GameState.EYESINSPECTION.screen;
        }
    }

    public void closeInspection(){
        
    }
}

enum GameState{
    MENU("MainMenuScreen"),
    GAME("YourGameScreen"),
    SETTINGS("SettingsScreen"),
    TEMPERATUREINSPECTION("TemperatureInspectionScreen"),
    EYESINSPECTION("EyesInspectionScreen"),
    BODYINSPECTION("BodyInspectionScreen");
    //PAUSE(""),

    public String screen;

    GameState(String screen){
        this.screen = screen;
    }
}
