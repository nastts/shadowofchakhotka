package nl.saxion.game;

import nl.saxion.game.Managers.InterfaceStateMachine;
import nl.saxion.game.Managers.NPCManager;
import nl.saxion.game.Screens.Inspect.BodyInspection;
import nl.saxion.game.Screens.Inspect.EyesInspection;
import nl.saxion.game.Screens.Inspect.TemperatureInspection;
import nl.saxion.game.Screens.MainWindowScreen;
import nl.saxion.game.Screens.MainMenuScreen;
import nl.saxion.game.Screens.SettingsScreen;
import nl.saxion.gameapp.GameApp;

import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {

        NPCManager npcManager = new NPCManager();
        InterfaceStateMachine interfaceStateMachine = new InterfaceStateMachine();
        BodyInspection bodyInspection = new BodyInspection(interfaceStateMachine, npcManager);
        TemperatureInspection temperatureInspection = new TemperatureInspection(interfaceStateMachine, npcManager);
        EyesInspection eyesInspection = new EyesInspection(interfaceStateMachine, npcManager);

        // Add screens
        GameApp.addScreen("MainMenuScreen", new MainMenuScreen(interfaceStateMachine));
        GameApp.addScreen("YourGameScreen", new MainWindowScreen(bodyInspection, temperatureInspection, eyesInspection, interfaceStateMachine, npcManager));
        GameApp.addScreen("SettingsScreen", new SettingsScreen(interfaceStateMachine));
        GameApp.addScreen("BodyInspectionScreen", bodyInspection);
        GameApp.addScreen("TemperatureInspectionScreen", temperatureInspection);
        GameApp.addScreen("EyesInspectionScreen", eyesInspection);

        // Start game loop and show main menu screen
        GameApp.start("Shadow Of Chakhotka", 800, 450, 60, false, interfaceStateMachine.getCurrentState());
    }
}
