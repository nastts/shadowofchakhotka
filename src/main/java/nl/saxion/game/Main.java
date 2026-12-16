package nl.saxion.game;

import nl.saxion.game.Managers.InterfaceStateMachine;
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

        BodyInspection bodyInspection = new BodyInspection();
        TemperatureInspection temperatureInspection = new TemperatureInspection();
        EyesInspection eyesInspection = new EyesInspection();
        InterfaceStateMachine interfaceStateMachine = new InterfaceStateMachine();

        // Add screens
        GameApp.addScreen("MainMenuScreen", new MainMenuScreen(interfaceStateMachine));
        GameApp.addScreen("YourGameScreen", new MainWindowScreen(bodyInspection, temperatureInspection, eyesInspection, interfaceStateMachine));
        GameApp.addScreen("SettingsScreen", new SettingsScreen(interfaceStateMachine));
        GameApp.addScreen("BodyInspectionScreen", bodyInspection);
        GameApp.addScreen("TemperatureInspectionScreen", temperatureInspection);
        GameApp.addScreen("EyesInspectionScreen", eyesInspection);

        // Start game loop and show main menu screen
        GameApp.start("Shadow Of Chakhotka", 800, 450, 60, false, interfaceStateMachine.getCurrentState());
    }
}
